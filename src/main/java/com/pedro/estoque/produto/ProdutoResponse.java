package com.pedro.estoque.produto;

public record ProdutoResponse(
    Long id,
    String sku,
    String nome,
    int quantidade,
    int estoqueMinimo,
    boolean abaixoDoMinimo) {

    public static ProdutoResponse from(Produto p){
        return new ProdutoResponse(
                p.getId(), p.getSku(), p.getNome(),
                p.getQuantidade(), p.getEstoqueMinimo(), p.abaixoDoMinimo());
    }
}
