package com.pedro.estoque.movimentacao;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pedro.estoque.produto.Produto;
import com.pedro.estoque.produto.ProdutoService;

@Service
public class MovimentacaoService {
    private final ProdutoService produtoService;
    private final MovimentacaoRepository repository;

    public MovimentacaoService(ProdutoService produtoService, MovimentacaoRepository repository){
        this.produtoService = produtoService;
        this.repository = repository;
    }

    @Transactional
    public Movimentacao registrarEntrada(Long produtoId, int quantidade){
        Produto produto = produtoService.buscar(produtoId);
        produto.registrarEntrada(quantidade);
        return repository.save(new Movimentacao(produto, TipoMovimentacao.ENTRADA, quantidade));
    }

    @Transactional
    public Movimentacao registrarSaida(Long produtoId, int quantidade){
        Produto produto = produtoService.buscar(produtoId);
        produto.registrarSaida(quantidade);
        return repository.save(new Movimentacao(produto, TipoMovimentacao.SAIDA, quantidade));
    }

    @Transactional
    public List<Movimentacao> historico(Long produtoId){
        produtoService.buscar(produtoId); //garante o 404 se o produto não existir
        return repository.findByProdutoIdOrderByDataHoraDesc(produtoId);
    }
}
