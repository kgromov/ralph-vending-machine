package org.kgromov;

public enum Product {
    COLA("Cola", 1.50),
    DIET_COLA("Diet Cola", 1.75),
    WATER("Water", 1.25),
    ORANGE_JUICE("Orange Juice", 2.00),
    CHIPS("Chips", 1.00),
    CANDY_BAR("Candy Bar", 0.75),
    GUM("Gum", 0.50);

    private final String displayName;
    private final double price;

    Product(String displayName, double price) {
        this.displayName = displayName;
        this.price = price;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return displayName;
    }
}