package com.pedro.estoque.produto;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
    Optional<Produto> findBySku(String sku);

    boolean existsBySku(String sku);

    @Query("select p from Produto p where p.quantidade < p.estoqueMinimo")
    List<Produto> findAbaixoDoMinimo();
}