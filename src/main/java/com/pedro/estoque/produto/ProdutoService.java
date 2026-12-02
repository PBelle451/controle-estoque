package com.pedro.estoque.produto;

import java.util.List;

import com.pedro.estoque.shared.ConflitoException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pedro.estoque.shared.RecursoNaoEncontradoException;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;
    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Produto cadastrar(String sku, String nome, int estoqueMinimo){
        if (repository.existsBySku(sku)) {
            throw new ConflitoException("SKU já cadastrado: " + sku);
        }
        return repository.save(new Produto(sku, nome, estoqueMinimo));
    }

    @Transactional(readOnly = true)
    public Produto buscar(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public List<Produto> listar(){
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Produto> listarAbaixoDoMinimo(){
        return repository.findAbaixoDoMinimo();
    }

}
