package org.kgromov;

import java.util.Objects;

public class Slot {
    private final Product product;
    private int quantity;

    public Slot(Product product, int initialQuantity) {
        if (initialQuantity < 0) {
            throw new IllegalArgumentException("Quantity must be non-negative");
        }
        this.product = Objects.requireNonNull(product);
        this.quantity = initialQuantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isInStock() {
        return quantity > 0;
    }

    public void decrementQuantity() {
        if (!isInStock()) {
            throw new IllegalStateException("Cannot decrement quantity when out of stock");
        }
        quantity--;
    }
}