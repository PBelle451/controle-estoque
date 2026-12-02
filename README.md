# controle-estoque
Projeto de Controle de Estoque feito em Java 25 com Maven, React, Spring e Hibernate
 
Eu fiz esse projeto para poder demonstrar no meu portfólio que tenho habilidades com Java 25, Hibernate e Spring
 Algo que estava deficiente no meu portfólio.


# Passo 1: Subir a Aplicação

.\mvnw.cmd spring-boot:run

# Passo 2: Cadastrar um produto

Invoke-RestMethod -Method Post -Uri http://localhost:8080/produtos -ContentType "application/json" -Body '{"sku":"CAFE-001","nome":"Café 500g","estoqueMinimo":10}'

