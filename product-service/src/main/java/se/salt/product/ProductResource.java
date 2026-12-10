package se.salt.product;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {

    private final List<Product> products = List.of(
            new Product(1, 50, "Banan (per styck)"),
            new Product(2, 100, "Mjölk (500 ml)"),
            new Product(3, 200, "Ris (500 g)"),
            new Product(4, 19, "RedBull (per styck)"),
            new Product(5, 10, "Öl (per styck)")
    );

    @GET
    public List<Product> getProducts() {
        return products;
    }
}
