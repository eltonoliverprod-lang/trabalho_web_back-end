# Baozi Store API

API REST de estudo para cadastro de clientes, produtos e pedidos, feita com Java 8, Spring Boot, Spring Data JPA e H2.

## Pré-requisitos

- JDK 8 ou superior
- Acesso à internet na primeira execução (o Maven Wrapper baixa o Maven e as dependências)

O JDK é necessário para compilar; apenas o JRE não basta. No PowerShell, configure `JAVA_HOME` para a pasta do JDK antes dos comandos, se ainda não estiver configurado:

```powershell
$env:JAVA_HOME = "C:\caminho\para\o\jdk"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

Confirme com `javac -version`.

## Executar

Na pasta do projeto:

```powershell
.\mvnw.cmd spring-boot:run
```

A API fica em `http://localhost:8080`. Abrir esse endereço no navegador mostra o status da API e os recursos disponíveis; os dados ficam em `/clientes`, `/produtos` e `/pedidos` (listas vazias `[]` até o primeiro cadastro).

O H2 é um banco em memória: os dados são apagados quando a aplicação é encerrada. O console opcional fica em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:baozistore`, usuário `sa`, senha em branco).

## Endpoints

| Entidade | Criar | Listar | Consultar por ID | Excluir |
|---|---|---|---|---|
| Cliente | `POST /clientes` | `GET /clientes` | `GET /clientes/{id}` | `DELETE /clientes/{id}` |
| Produto | `POST /produtos` | `GET /produtos` | `GET /produtos/{id}` | `DELETE /produtos/{id}` |
| Pedido | `POST /pedidos` | `GET /pedidos` | `GET /pedidos/{id}` | `DELETE /pedidos/{id}` |

As criações respondem `201 Created`, as consultas `200 OK` e as exclusões `204 No Content`. IDs inexistentes respondem `404 Not Found`; campos inválidos são rejeitados pela validação.

### Exemplos de JSON

`POST /clientes`

```json
{
  "nome": "EltonSilva5403139",
  "clienteDesde": "2026-11-30"
}
```

`POST /produtos`

```json
{
  "nome": "Baozi Tradicional",
  "preco": 8.50,
  "estoque": true
}
```

`POST /pedidos` (use os IDs retornados pelas criações)

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 4
}
```

Um pedido referencia cliente e produto existentes. Para excluí-los, exclua primeiro os pedidos que os referenciam.

## Testar

```powershell
.\mvnw.cmd test
```

Para fazer as requisições e salvar IDs automaticamente no Postman, importe `postman/Baozi-Store.postman_collection.json`. A coleção vem na ordem adequada para criar, consultar e excluir os registros.

