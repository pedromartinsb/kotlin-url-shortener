# URL Shortener API

Projeto de estudo de Kotlin + Spring Boot com arquitetura hexagonal.

## Stack

- Kotlin + Spring Boot 3
- MongoDB
- Gradle Kotlin DSL
- Java 21

## Arquitetura

O projeto segue arquitetura hexagonal (ports & adapters):

```
domain/          → núcleo da aplicação, zero dependência de framework
application/     → orquestra o domínio (services)
adapter/inbound  → entrada (controllers REST)
adapter/outbound → saída (MongoDB, gerador de slug)
```

## Pré-requisitos

- Java 21
- Docker

## Como rodar

**1. Suba o MongoDB:**

```bash
docker compose up -d
```

**2. Suba a aplicação:**

```bash
./gradlew bootRun
```

A API estará disponível em `http://localhost:8082`.

## Endpoints

### Encurtar URL

```bash
POST /shorten
Content-Type: application/json

{ "url": "https://kotlinlang.org" }
```

Resposta:

```json
{
  "slug": "8f1b6f52",
  "originalUrl": "https://kotlinlang.org",
  "shortUrl": "http://localhost:8082/8f1b6f52"
}
```

### Redirecionar

```bash
GET /:slug
```

Retorna `302 Found` com o header `Location` apontando para a URL original.

### Estatísticas

```bash
GET /stats/:slug
```

Resposta:

```json
{
  "slug": "8f1b6f52",
  "originalUrl": "https://kotlinlang.org",
  "clickCount": 3,
  "createdAt": "2026-04-14T21:41:00Z"
}
```

## Configuração do MongoDB

A aplicação espera um MongoDB com usuário dedicado. Para criar:

```bash
docker exec -it mongodb mongosh -u root -p root --authenticationDatabase admin
```

```javascript
use urlshortener
db.createUser({
  user: "urlshortener",
  pwd: "urlshortener",
  roles: [{ role: "readWrite", db: "urlshortener" }]
})
```

Configure a URI no `application.yml`:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://urlshortener:urlshortener@localhost:27017/urlshortener?authSource=urlshortener
```

## Conceitos Kotlin aplicados

| Conceito | Onde aparece |
|---|---|
| `data class` | `ShortenedUrl`, `ClickEvent`, requests e responses |
| `sealed class` | `DomainError` — modelagem de erros sem exceções |
| `null safety` (`?.`, `?:`) | `MongoUrlRepository.findBySlug` |
| `Result.fold()` | `UrlController` — tratamento de sucesso/falha |
| Extension functions | Mapeamento `toDocument()` / `toDomain()` |
| Valores default | Parâmetros de `data class` com `= Instant.now()` |
| `object` / `companion object` | A explorar nas próximas fases |
| Coroutines | A explorar nas próximas fases |