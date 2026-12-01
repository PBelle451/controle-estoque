package com.pedro.estoque.movimentacao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    List<Movimentacao> findByProdutoIdOrderByDataHoraDesc(Long produtoId);
}
