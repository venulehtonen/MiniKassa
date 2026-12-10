package se.salt.checkout;

import java.util.List;

public record CheckoutResponse(List<Product> products, int totalPrice) {
}
