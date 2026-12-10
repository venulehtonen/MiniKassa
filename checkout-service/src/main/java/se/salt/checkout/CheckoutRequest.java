package se.salt.checkout;

import java.util.List;

public record CheckoutRequest(List<Integer> productIds) {
}
