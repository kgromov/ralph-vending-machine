package org.kgromov;

public sealed interface PurchaseResult permits PurchaseResult.Success, PurchaseResult.InsufficientFunds, PurchaseResult.OutOfStock {
    record Success(Product product) implements PurchaseResult {}
    record InsufficientFunds(double amountNeeded) implements PurchaseResult {}
    record OutOfStock(Product product) implements PurchaseResult {}
}