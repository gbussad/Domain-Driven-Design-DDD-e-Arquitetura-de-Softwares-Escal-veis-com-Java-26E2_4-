# PetFriends - Microsservicos DDD

Projeto executavel com tres microsservicos Spring Boot:

- `pedidos`: simula mudancas de estado do agregado Pedido e publica eventos de dominio no Kafka.
- `almoxarifado`: consome evento de pedido aprovado e reserva estoque.
- `transporte`: consome evento de pedido pronto para envio e cria entrega.

## Como executar

Na raiz do projeto:

```bash
docker compose up -d --build
```

Servicos:

- Pedidos: http://localhost:8081
- Almoxarifado: http://localhost:8082
- Transporte: http://localhost:8083
- Kafka: http://localhost:9092
- Zipkin: http://localhost:9411
- Kibana: http://localhost:5601
- Elasticsearch: http://localhost:9200

## URLs para Postman

## Como preencher no Postman

Quando tiver `Content-Type: application/json`, coloque na aba `Headers` do Postman:

```text
Key: Content-Type
Value: application/json
```

O JSON do exemplo vai na aba `Body`, escolhendo:

```text
raw -> JSON
```

Quando tiver `X-Correlation-Id`, coloque tambem na aba `Headers` do Postman:

```text
Key: X-Correlation-Id
Value: postman-001
```

Pode usar qualquer valor simples, como `teste-001`, `pedido-001` ou `postman-001`. Se nao enviar, o sistema tambem funciona.

### Pedidos - http://localhost:8081

Listar pedidos:

```http
GET http://localhost:8081/pedidos
```

Buscar pedido:

```http
GET http://localhost:8081/pedidos/pedido-001
```

Criar pedido:

```http
POST http://localhost:8081/pedidos
Content-Type: application/json

{
  "id": "pedido-postman-001",
  "clienteId": "cliente-100",
  "enderecoEntrega": {
    "logradouro": "Rua das Flores",
    "numero": "123",
    "bairro": "Centro",
    "cidade": "Niteroi",
    "estado": "RJ",
    "cep": "24000-000"
  },
  "itens": [
    {
      "produtoId": "produto-001",
      "sku": "RACAO-CAO-001",
      "nomeProduto": "Racao premium para caes",
      "quantidade": 1
    }
  ]
}
```

Aprovar pedido e publicar evento para o Almoxarifado:

```http
POST http://localhost:8081/pedidos/pedido-001/aprovar
X-Correlation-Id: postman-001
```

Marcar pedido pronto para envio e publicar evento para o Transporte:

```http
POST http://localhost:8081/pedidos/pedido-001/pronto-envio
X-Correlation-Id: postman-001
```

Cancelar pedido:

```http
POST http://localhost:8081/pedidos/pedido-002/cancelar
```

### Almoxarifado - http://localhost:8082

Listar estoque:

```http
GET http://localhost:8082/estoque
```

Buscar item de estoque por ID:

```http
GET http://localhost:8082/estoque/1
```

Buscar estoque por produto:

```http
GET http://localhost:8082/estoque/produto?produtoId=produto-001
```

Cadastrar item de estoque:

```http
POST http://localhost:8082/estoque
Content-Type: application/json

{
  "produtoId": "produto-postman-001",
  "sku": "GUIA-CAO-001",
  "nomeProduto": "Guia para caes",
  "quantidadeDisponivel": 15
}
```

Repor estoque:

```http
POST http://localhost:8082/estoque/1/repor
Content-Type: application/json

{
  "quantidade": 5
}
```

### Transporte - http://localhost:8083

Listar entregas:

```http
GET http://localhost:8083/entregas
```

Buscar entrega por ID:

```http
GET http://localhost:8083/entregas/1
```

Buscar entrega por pedido:

```http
GET http://localhost:8083/entregas/pedido?pedidoId=pedido-entrega-001
```

Cadastrar entrega manual:

```http
POST http://localhost:8083/entregas
Content-Type: application/json

{
  "pedidoId": "pedido-manual-001",
  "clienteId": "cliente-200",
  "enderecoEntrega": {
    "logradouro": "Avenida Brasil",
    "numero": "500",
    "bairro": "Centro",
    "cidade": "Rio de Janeiro",
    "estado": "RJ",
    "cep": "20000-000"
  }
}
```

Iniciar transporte:

```http
POST http://localhost:8083/entregas/1/iniciar-transporte
```

Marcar como entregue:

```http
POST http://localhost:8083/entregas/1/entregar
```

Marcar como devolvido:

```http
POST http://localhost:8083/entregas/1/devolver
```

Marcar como extraviado:

```http
POST http://localhost:8083/entregas/1/extraviar
```

## Teste rapido do fluxo

Publicar evento para o Almoxarifado:

```bash
curl -X POST http://localhost:8081/pedidos/pedido-001/aprovar -H "X-Correlation-Id: teste-001"
curl http://localhost:8082/estoque
```

Publicar evento para o Transporte:

```bash
curl -X POST http://localhost:8081/pedidos/pedido-001/pronto-envio -H "X-Correlation-Id: teste-001"
curl http://localhost:8083/entregas
```

## Estrutura dos microsservicos

Cada micro segue a ideia das imagens de referencia:

```text
src/main/java/br/infnet/<micro>
+-- config
+-- controller
+-- domain/model
+-- dto/request
+-- dto/response
+-- enums
+-- events
+-- infra/kafka
+-- mapper
+-- repository
+-- service
```

Nem todos os micros precisam de todos os pacotes. A organizacao segue o mesmo estilo simples do `ms-analytics`: controller fino, service com regra, mapper para montar response e DTOs separados.

## Atendimento ao enunciado

### DDD e decomposicao

No `PetFriends_Almoxarifado`, o agregado mais representativo e `ItemEstoque`, implementado em `almoxarifado/src/main/java/br/infnet/almoxarifado/domain/model/ItemEstoque.java`. Seu repository e `ItemEstoqueRepository`. O Value Object usado pelo agregado e `Quantidade`, que concentra as regras de disponibilidade e reserva.

No `PetFriends_Transporte`, o agregado mais representativo e `Entrega`, implementado em `transporte/src/main/java/br/infnet/transporte/domain/model/Entrega.java`. Seu repository e `EntregaRepository`. O Value Object usado pelo agregado e `EnderecoEntrega`, que representa o endereco como valor do dominio.

### Eventos de dominio

A funcionalidade sincrona diretamente afetada no `PetFriends_Web` e o acompanhamento/status do pedido. O cliente chama `Pedidos` via REST, mas o avanco para preparacao, estoque reservado e envio depende de eventos consumidos por `Almoxarifado` e `Transporte`.

Enviar evento somente com o ID do agregado gera evento leve, mas obriga o consumidor a buscar dados em outro servico, aumentando acoplamento temporal e dependencia de disponibilidade. Enviar payload completo deixa o consumidor mais autonomo, mas exige cuidado com versionamento e evita incluir dados desnecessarios.

Evento para `PetFriends_Almoxarifado`: `PedidoAprovadoEvent`, com `pedidoId`, `clienteId`, `correlationId`, data/hora e lista de itens (`produtoId`, `sku`, `nomeProduto`, `quantidade`). Esse payload contem o necessario para reservar estoque sem chamar `Pedidos`.

Evento para `PetFriends_Transporte`: `PedidoProntoParaEnvioEvent`, com `pedidoId`, `clienteId`, `correlationId`, data/hora e `enderecoEntrega`. Esse payload contem o necessario para abrir uma entrega sem buscar dados no microsservico de pedidos.

### Comunicacao assincrona

O `Almoxarifado` tem `KafkaConsumerConfig`, `PedidoEventConsumer` e `PedidoEventoService` para receber e tratar eventos de pedido aprovado.

O `Transporte` tem `KafkaConsumerConfig`, `PedidoEventConsumer` e `PedidoEventoService` para receber e tratar eventos de pedido pronto para envio.

O `Pedidos` tem `KafkaProducerConfig` e `PedidoEventoPublisherService` para publicar eventos nos topicos Kafka `petfriends.pedido.aprovado` e `petfriends.pedido.pronto-envio`.

### Observabilidade

Gateway de Servico e uma porta unica de entrada para clientes acessarem os microsservicos. Vantagens: centraliza roteamento, autenticacao, rate limit e politica de seguranca. Desvantagens: pode virar gargalo, ponto unico de falha e camada extra de complexidade.

ID de Correlacao e um identificador propagado entre chamadas, eventos e logs para reconstruir uma requisicao distribuida. Seus pre-requisitos sao: gerar ou receber o ID na borda, propagar em headers/eventos, registrar nos logs e manter padrao comum entre os servicos.

Micrometer coleta metricas e traces de aplicacoes Spring. Com `micrometer-tracing` e Zipkin, os spans gerados pelos microsservicos sao enviados ao Zipkin para visualizar latencia e caminho das requisicoes/eventos.

Agregador de Logs centraliza logs de varios servicos em um local pesquisavel, como ELK. Vantagens: busca unificada, auditoria, diagnostico e correlacao por trace/correlation ID. Desvantagens: custo operacional, consumo de recursos e necessidade de cuidar de retencao e dados sensiveis.
