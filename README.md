# Escola API

Sou o Nelson Matete e fiz este projecto na Ficha Prática 3 de Programação VI, no ISCED-Huíla. É uma API REST em Spring Boot, ligada ao MySQL, para gerir professores, disciplinas, estudantes e classificações.

## Como executar

Uso o Java 17 e o MySQL.

1. Crio a base de dados:

   ```sql
   CREATE DATABASE escola_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Copio `src/main/resources/application.properties.example` para `application.properties`, na mesma pasta, e ponho a porta, o utilizador e a palavra-passe do meu MySQL. Este ficheiro não vai para o GitHub.
3. Inicio a aplicação com `./mvnw spring-boot:run` (no PowerShell, `.\mvnw.cmd spring-boot:run`).

A API fica em `http://localhost:8080`.

## Endpoints

| Recurso | Endereço |
|---|---|
| Professores | `/api/professores` |
| Disciplinas | `/api/disciplinas` |
| Estudantes | `/api/estudantes` |
| Classificações | `/api/classificacoes` |

Em todos uso `GET` para listar, `GET /{id}` para consultar, `POST` para criar, `PUT /{id}` para actualizar e `DELETE /{id}` para apagar. Com `GET /api/classificacoes/estudante/{id}` vejo as notas de um estudante.

## Exemplos

Crio primeiro o professor e o estudante, depois a disciplina e só no fim a classificação, por causa das chaves estrangeiras.

`POST /api/professores`

```json
{ "nome": "Ana Tchissola", "email": "ana@escola.ao", "especialidade": "Informática" }
```

`POST /api/estudantes`

```json
{ "nome": "João Manuel", "matricula": "2026045", "email": "joao@escola.ao" }
```

`POST /api/disciplinas`

```json
{ "nome": "Programação VI", "cargaHoraria": 60, "professor": { "id": 1 } }
```

`POST /api/classificacoes`

```json
{ "nota": 15.5, "observacao": "Bom", "estudante": { "id": 1 }, "disciplina": { "id": 1 } }
```

## Respostas de erro

| Código | Quando aparece |
|---|---|
| 400 | Envio dados inválidos ou esqueço o ID do professor, estudante ou disciplina |
| 404 | Procuro um ID que não existe |
| 409 | Repito um e-mail ou uma matrícula, ou tento apagar um registo que ainda está em uso |

O 409 não estava na ficha. Acrescentei-o porque nestes casos a API respondia com o erro 500.
