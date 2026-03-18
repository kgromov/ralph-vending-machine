package org.kgromov;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VendingMachine {
    private double balance;
    private final List<Slot> slots;

    public VendingMachine() {
        this.balance = 0.0;
        this.slots = new ArrayList<>();
        initializeInventory();
    }

    private void initializeInventory() {
        // Initialize slots with products and quantities
        slots.add(new Slot(Product.COLA, 5));
        slots.add(new Slot(Product.DIET_COLA, 5));
        slots.add(new Slot(Product.WATER, 5));
        slots.add(new Slot(Product.ORANGE_JUICE, 5));
        slots.add(new Slot(Product.CHIPS, 5));
        slots.add(new Slot(Product.CANDY_BAR, 5));
        slots.add(new Slot(Product.GUM, 5));
    }

    public void insertMoney(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }

    public double collectChange() {
        double change = balance;
        balance = 0.0;
        return change;
    }

    public List<Slot> getSlots() {
        // Return defensive copy to prevent external modification
        return Collections.unmodifiableList(new ArrayList<>(slots));
    }

    public PurchaseResult purchase(Product product) {
        // Find the slot for the requested product
        Slot slot = slots.stream()
                .filter(s -> s.getProduct() == product)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Product not found: " + product));

        // Check if product is in stock
        if (!slot.isInStock()) {
            return new PurchaseResult.OutOfStock(product);
        }

        // Check if user has sufficient funds
        if (balance < product.getPrice()) {
            double amountNeeded = product.getPrice() - balance;
            return new PurchaseResult.InsufficientFunds(amountNeeded);
        }

        // Process the purchase
        balance -= product.getPrice();
        slot.decrementQuantity();
        return new PurchaseResult.Success(product);
    }
}