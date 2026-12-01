package com.pedro.estoque.movimentacao;

import java.time.Instant;
import com.pedro.estoque.produto.Produto;

import jakarta.persistence.*;


@Entity
@Table(name = "movimentacoes")
public class Movimentacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id")
    private Produto produto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoMovimentacao tipo;

    @Column(nullable = false)
    private int quantidade;

    @Column(name = "saldo_apos", nullable = false)
    private int saldoApos;

    @Column(name = "data_hora", nullable = false, updatable = false)
    private Instant dataHora;

    protected Movimentacao() {}

    public Movimentacao(Produto produto, TipoMovimentacao tipo, int quantidade){
        this.produto = produto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.saldoApos = produto.getQuantidade();
        this.dataHora = Instant.now();
    }

    public Long getId() { return id; }
    public Produto getProduto() { return produto; }
    public TipoMovimentacao getTipo() { return tipo; }
    public int getQuantidade() { return quantidade; }
    public int getSaldoApos() { return saldoApos; }
    public Instant getDataHora() { return dataHora; }
}
