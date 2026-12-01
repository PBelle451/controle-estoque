package com.pedro.estoque.movimentacao;

import java.time.Instant;

public record MovimentacaoResponse(
        Long id,
        Long produtoId,
        TipoMovimentacao tipo,
        int quantidade,
        int saldoApos,
        Instant dataHora) {

    public static MovimentacaoResponse from(Movimentacao m){
        return new MovimentacaoResponse(
                m.getId(), m.getProduto().getId(), m.getTipo(),
                m.getQuantidade(), m.getSaldoApos(), m.getDataHora());
    }
}
