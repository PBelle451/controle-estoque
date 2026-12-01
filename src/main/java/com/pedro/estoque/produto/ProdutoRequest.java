package com.pedro.estoque.produto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProdutoRequest (
    @NotBlank @Size(max = 50) String sku,
    @NotBlank @Size(max = 255) String nome,
    @Min(0) int estoqueMinimo) {

}

