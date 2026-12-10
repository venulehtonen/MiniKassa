package se.salt.checkout;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;

@QuarkusTest
class CheckoutResourceTest {

    @InjectMock
    @RestClient
    ProductClient productClient;

    @BeforeEach
    void setUp() {
        when(productClient.getProducts()).thenReturn(List.of(
                new Product(1, 50, "Banan (per styck)"),
                new Product(2, 100, "Mjölk (500 ml)")
        ));
    }

    @Test
    void shouldCalculateCheckoutTotal() {
        given()
                .contentType("application/json")
                .body("{\"productIds\":[1,2,1]}")
                .when().post("/checkout")
                .then()
                .statusCode(200)
                .body("products.size()", is(3))
                .body("totalPrice", is(200));
    }
}
