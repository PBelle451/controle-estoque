package com.pedro.estoque.movimentacao;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos/{produtoId}")
public class MovimentacaoController {

    private final MovimentacaoService service;

    public MovimentacaoController(MovimentacaoService service){
        this.service = service;
    }

    @PostMapping("/entradas")
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoResponse entrada(@PathVariable Long produtoId,
                                        @Valid @RequestBody MovimentacaoRequest request){
        return MovimentacaoResponse.from(service.registrarEntrada(produtoId, request.quantidade()));
    }

    @PostMapping("/saidas")
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoResponse saida(@PathVariable Long produtoId,
                                      @Valid @RequestBody MovimentacaoRequest request){
        return MovimentacaoResponse.from(service.registrarSaida(produtoId, request.quantidade()));
    }

    @GetMapping("/movimentacoes")
    public List<MovimentacaoResponse> historico(@PathVariable Long produtoId){
        return service.historico(produtoId).stream().map(MovimentacaoResponse::from).toList();
    }
}
