package se.salt.checkout;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/products")
@RegisterRestClient(configKey = "product-api")
public interface ProductClient {

    @GET
    List<Product> getProducts();
}
