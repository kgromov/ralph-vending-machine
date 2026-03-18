package org.kgromov;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VendingMachineTest {

    private VendingMachine vendingMachine;

    @BeforeEach
    void setUp() {
        vendingMachine = new VendingMachine();
    }

    @Test
    @DisplayName("insertMoney increases balance")
    void insertMoney_increasesBalance() {
        // Given
        double initialBalance = vendingMachine.getBalance();

        // When
        vendingMachine.insertMoney(2.50);

        // Then
        assertThat(vendingMachine.getBalance()).isEqualTo(initialBalance + 2.50);
    }

    @Test
    @DisplayName("insertMoney with negative amount throws exception")
    void insertMoney_negativeAmount_throwsException() {
        // When/Then
        assertThatThrownBy(() -> vendingMachine.insertMoney(-1.0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("getBalance returns current balance")
    void getBalance_returnsCurrentBalance() {
        // Given
        vendingMachine.insertMoney(3.75);

        // When
        double balance = vendingMachine.getBalance();

        // Then
        assertThat(balance).isEqualTo(3.75);
    }

    @Test
    @DisplayName("collectChange returns balance and resets to zero")
    void collectChange_returnsBalanceAndResets() {
        // Given
        vendingMachine.insertMoney(4.25);

        // When
        double change = vendingMachine.collectChange();

        // Then
        assertThat(change).isEqualTo(4.25);
        assertThat(vendingMachine.getBalance()).isZero();
    }

    @Test
    @DisplayName("getSlots returns defensive copy of slots")
    void getSlots_returnsDefensiveCopy() {
        // Given
        List<Slot> slots = vendingMachine.getSlots();

        // When
        boolean sameReference = slots == vendingMachine.getSlots();
        boolean slotsEqualContent = slots.size() == vendingMachine.getSlots().size();

        // Then
        assertThat(sameReference).isFalse(); // Should be different objects
        assertThat(slotsEqualContent).isTrue(); // But same content
    }

    @Test
    @DisplayName("purchase returns Success when product in stock and sufficient funds")
    void purchase_successWhenInStockAndSufficientFunds() {
        // Given
        vendingMachine.insertMoney(2.00); // Enough for COLA ($1.50)
        Product product = Product.COLA;

        // When
        PurchaseResult result = vendingMachine.purchase(product);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.Success.class);
        PurchaseResult.Success success = (PurchaseResult.Success) result;
        assertThat(success.product()).isEqualTo(product);
        assertThat(vendingMachine.getBalance()).isEqualTo(0.50); // 2.00 - 1.50
    }

    @Test
    @DisplayName("purchase returns InsufficientFunds when balance too low")
    void purchase_insufficientFundsWhenBalanceTooLow() {
        // Given
        vendingMachine.insertMoney(1.00); // Not enough for COLA ($1.50)
        Product product = Product.COLA;

        // When
        PurchaseResult result = vendingMachine.purchase(product);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.InsufficientFunds.class);
        PurchaseResult.InsufficientFunds insufficient = (PurchaseResult.InsufficientFunds) result;
        assertThat(insufficient.amountNeeded()).isEqualTo(0.50); // 1.50 - 1.00
        assertThat(vendingMachine.getBalance()).isEqualTo(1.00); // Balance unchanged
    }

    @Test
    @DisplayName("purchase returns OutOfStock when product quantity is zero")
    void purchase_outOfStockWhenQuantityZero() {
        // Given
        Product product = Product.COLA;
        // Insert enough money for 5 purchases (5 * 1.50 = 7.50)
        vendingMachine.insertMoney(7.50);

        // Make the product out of stock by purchasing all available items
        vendingMachine.purchase(product); // First purchase
        vendingMachine.purchase(product); // Second purchase
        vendingMachine.purchase(product); // Third purchase
        vendingMachine.purchase(product); // Fourth purchase
        vendingMachine.purchase(product); // Fifth purchase - should deplete stock

        // Verify it's actually out of stock
        Slot colaSlot = vendingMachine.getSlots().stream()
                .filter(s -> s.getProduct() == Product.COLA)
                .findFirst()
                .orElseThrow();
        assertThat(colaSlot.getQuantity()).isZero();

        // When
        PurchaseResult result = vendingMachine.purchase(product);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.OutOfStock.class);
        PurchaseResult.OutOfStock outOfStock = (PurchaseResult.OutOfStock) result;
        assertThat(outOfStock.product()).isEqualTo(product);
        assertThat(vendingMachine.getBalance()).isEqualTo(0.00); // Balance should be 0 after 5 purchases
    }

    @Test
    @DisplayName("purchase decreases product quantity when successful")
    void purchase_decreasesQuantityWhenSuccessful() {
        // Given
        vendingMachine.insertMoney(2.00);
        Product product = Product.COLA;
        Slot colaSlot = vendingMachine.getSlots().stream()
                .filter(s -> s.getProduct() == Product.COLA)
                .findFirst()
                .orElseThrow();
        int initialQuantity = colaSlot.getQuantity();

        // When
        vendingMachine.purchase(product);

        // Then
        assertThat(colaSlot.getQuantity()).isEqualTo(initialQuantity - 1);
    }
}