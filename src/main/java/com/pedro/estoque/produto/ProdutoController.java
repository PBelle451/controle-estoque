package com.pedro.estoque.produto;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;

    public ProdutoController(ProdutoService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProdutoResponse> cadastrar(@Valid @RequestBody ProdutoRequest request) {
        Produto produto = service.cadastrar(request.sku(), request.nome(), request.estoqueMinimo());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(produto.getId()).toUri();
        return ResponseEntity.created(location).body(ProdutoResponse.from(produto));
    }

    @GetMapping
    public List<ProdutoResponse> listar(){
        return service.listar().stream().map(ProdutoResponse::from).toList();
    }

    @GetMapping("/abaixo-do-minimo")
    public List<ProdutoResponse> listarAbaixoDoMinimo(){
        return service.listarAbaixoDoMinimo().stream().map(ProdutoResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ProdutoResponse buscar(@PathVariable Long id) {
        return ProdutoResponse.from(service.buscar(id));
    }
}
