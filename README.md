# 📚 GET, PUT, PATCH e DELETE - FULLSTACK

Atividade aula 24/01

## 🎯 Objetivo 1
GET /hello/{nome}
Retorna: "Olá, {nome}!"
GET /calc/soma?a=10&b=5 ou /calc/soma/{a}/{b}
Retorna: {"resultado":15}
Se faltar a ou b, retornar erro 400 com mensagem clara.
GET /temperatura/convert?valor=30&de=C&para=F
Converte temperatura.
Validar de/para (só C/F/K). Se inválido: 400.

## 🎯 Objetivo 2
Para a nossa lista de Pessoas, implemente:
PUT /pessoa/{id}
Substitui tudo (id e nome).
PATCH /pessoa/{id}
Atualiza parcial (ex.: só nome).
DELETE /pessoa/{id}
Remove e retorna 204.

---

## 🚀 Tecnologias Utilizadas
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Swagger (OpenAPI)

---


São os principais métodos ou "verbos" do protocolo HTTP, utilizados para definir ações em um servidor web, formando a base do CRUD (Criar, Ler, Atualizar, Deletar)
