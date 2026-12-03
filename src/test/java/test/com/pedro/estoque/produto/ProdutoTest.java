package test.com.pedro.estoque.produto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.pedro.estoque.produto.Produto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.pedro.estoque.shared.EstoqueInsuficienteException;

class ProdutoTest {

    private Produto produto;

    @BeforeEach
    void setUp() {
        produto = new Produto("CAFE-001", "Cafe 500g", 10);
    }

    @Test
    void produtoNovoComecaComSaldoZero() {
        assertThat(produto.getQuantidade()).isZero();
    }

    @Test
    void entradaDeveSomarAoSaldo() {
        produto.registrarEntrada(20);
        produto.registrarEntrada(5);

        assertThat(produto.getQuantidade()).isEqualTo(25);
    }

    @Test
    void saidaDeveSubtrairDoSaldo() {
        produto.registrarEntrada(20);
        produto.registrarSaida(5);

        assertThat(produto.getQuantidade()).isEqualTo(15);
    }

    @Test
    void saidaMaiorQueOSaldoDeveFalharEPreservarOSaldo() {
        produto.registrarEntrada(10);

        assertThatThrownBy(() -> produto.registrarSaida(11))
                .isInstanceOf(EstoqueInsuficienteException.class)
                .hasMessageContaining("disponível 10");

        assertThat(produto.getQuantidade()).isEqualTo(10);
    }

    @Test
    void quantidadeNaoPositivaDeveSerRejeitada() {
        assertThatThrownBy(() -> produto.registrarEntrada(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> produto.registrarSaida(-3))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void deveSinalizarQuandoEstiverAbaixoDoMinimo() {
        produto.registrarEntrada(10);
        assertThat(produto.abaixoDoMinimo()).isFalse(); // igual ao mínimo ainda é aceitável

        produto.registrarSaida(1);
        assertThat(produto.abaixoDoMinimo()).isTrue();
    }
}