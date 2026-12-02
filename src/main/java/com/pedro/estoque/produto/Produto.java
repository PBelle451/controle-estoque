package com.pedro.estoque.produto;

import com.pedro.estoque.shared.EstoqueInsuficienteException;
import jakarta.persistence.*;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long versao;

    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private int quantidade;

    @Column(name = "estoque_minimo", nullable = false)
    private int estoqueMinimo;

    protected Produto() {}  //Não coloca nada aqui, é só por exigência.

    public Produto(String sku, String nome, int estoqueMinimo){
        this.sku = sku;
        this.nome = nome;
        this.estoqueMinimo = estoqueMinimo;
        this.quantidade = 0;
    }

    public void registrarEntrada(int qtd){
        if (qtd <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva");
        this.quantidade += qtd;
    }

    public void registrarSaida(int qtd){
        if (qtd <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva");
        if (qtd > this.quantidade) {
            throw new EstoqueInsuficienteException("Estoque insuficiente: " + this.quantidade);
        }
        this.quantidade -= qtd;
    }

    public boolean abaixoDoMinimo(){
        return quantidade < estoqueMinimo;
    }

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }
    public int getEstoqueMinimo() { return estoqueMinimo; }
}
