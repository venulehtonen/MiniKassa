package se.salt.checkout;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Path("/checkout")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CheckoutResource {

    private final ProductClient productClient;

    public CheckoutResource(@RestClient ProductClient productClient) {
        this.productClient = productClient;
    }

    @POST
    public CheckoutResponse checkout(CheckoutRequest request) {
        if (request == null || request.productIds() == null || request.productIds().isEmpty()) {
            throw new BadRequestException("productIds must not be empty");
        }

        Map<Integer, Product> productsById = productClient.getProducts().stream()
                .collect(Collectors.toMap(Product::id, Function.identity()));

        List<Product> selectedProducts = request.productIds().stream()
                .map(productsById::get)
                .peek(product -> {
                    if (product == null) {
                        throw new BadRequestException("Unknown product id");
                    }
                })
                .toList();

        int totalPrice = selectedProducts.stream()
                .mapToInt(Product::price)
                .sum();

        return new CheckoutResponse(selectedProducts, totalPrice);
    }
}
