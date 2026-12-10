# MiniKassa

MiniKassa har två Quarkus-tjänster. Product Service håller produktkatalogen i minnet. Checkout Service hämtar katalogen via Quarkus REST Client när den tar emot en beställning och summerar priserna för de valda produkterna.

```mermaid
flowchart LR
    P[Postman] -->|GET /products| Catalog[Product Service · 8081]
    P -->|POST /checkout| Checkout[Checkout Service · 8082]
    Checkout -->|REST Client · GET /products| Catalog
```

| Tjänst | Endpoint | Svar |
| --- | --- | --- |
| Product Service | `GET http://localhost:8081/products` | Produktkatalog med `id`, `name` och `price`. |
| Checkout Service | `POST http://localhost:8082/checkout` | Valda produkter i `products` och summan i `totalPrice`. |

Skicka `{"productIds":[1,2,1]}` som JSON för en beställning med tre produkter och totalsumman `200`. Upprepade ID:n räknas en gång per förekomst. En tom lista eller ett okänt produkt-ID ger HTTP 400.

Checkout Service använder `quarkus.rest-client.product-api.url` i `checkout-service/src/main/resources/application.properties` för att hitta Product Service. Standardvärdet är `http://localhost:8081`.

## Kör lokalt

Använd JDK 17 eller senare och Maven. Kör kommandona från repots rot, i varsin terminal.

```sh
mvn -f product-service/pom.xml quarkus:dev
```

```sh
mvn -f checkout-service/pom.xml quarkus:dev
```

## Testa i Postman

Starta båda tjänsterna, importera [MiniKassa.postman_collection.json](postman/MiniKassa.postman_collection.json) och kör samlingen i Postmans Collection Runner. Den kontrollerar att produktlistan innehåller fem produkter och att checkout ger totalsumman 200. Samma samling kan köras från terminalen med Node.js och Newman.

```sh
npx --yes newman run postman/MiniKassa.postman_collection.json
```

## Kör JUnit-testerna

```sh
mvn -f product-service/pom.xml test
mvn -f checkout-service/pom.xml test
```

Checkout-testet använder en mockad REST-klient. Postman-samlingens checkout-anrop verifierar kommunikationen mellan de två körande tjänsterna.
