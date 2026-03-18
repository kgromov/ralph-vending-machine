package org.kgromov;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SlotTest {

    @Test
    @DisplayName("isInStock returns true when quantity is greater than zero")
    void isInStock_withPositiveQuantity_returnsTrue() {
        // Given
        var slot = new Slot(Product.COLA, 5);
        // When
        boolean result = slot.isInStock();
        // Then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("isInStock returns false when quantity is zero")
    void isInStock_withZeroQuantity_returnsFalse() {
        // Given
        var slotWithZero = new Slot(Product.COLA, 0);

        // When
        boolean zeroResult = slotWithZero.isInStock();

        // Then
        assertThat(zeroResult).isFalse();
    }

    @Test
    @DisplayName("constructor throws IllegalArgumentException for negative quantity")
    void constructor_negativeQuantity_throwsException() {
        // When/Then
        assertThatThrownBy(() -> new Slot(Product.COLA, -1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Quantity must be non-negative");
    }

    @Test
    @DisplayName("decrementQuantity decreases quantity by 1 when in stock")
    void decrementQuantity_decrementsQuantityWhenInStock() {
        // Given
        var slot = new Slot(Product.COLA, 5);
        // When
        slot.decrementQuantity();
        // Then
        assertThat(slot.getQuantity()).isEqualTo(4);
    }

    @Test
    @DisplayName("decrementQuantity throws exception when quantity is 0")
    void decrementQuantity_throwsExceptionWhenOutOfStock() {
        // Given
        var slot = new Slot(Product.COLA, 0);
        // When & Then
        assertThatThrownBy(() -> slot.decrementQuantity())
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("Cannot decrement quantity when out of stock");
    }
}