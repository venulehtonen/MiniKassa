package se.salt.product;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@QuarkusTest
class ProductResourceTest {

    @Test
    void shouldReturnProducts() {
        given()
                .when().get("/products")
                .then()
                .statusCode(200)
                .body("", hasSize(5))
                .body("[0].id", is(1))
                .body("[0].name", is("Banan (per styck)"))
                .body("[0].price", is(50));
    }
}
