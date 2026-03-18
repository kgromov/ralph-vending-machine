package org.kgromov;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ProductTest {

    @Test
    @DisplayName("COLA has correct display name and price")
    void cola_withCorrectValues_setsCorrectDisplayNameAndPrice() {
        // Given
        Product cola = Product.COLA;

        // When
        String displayName = cola.getDisplayName();
        double price = cola.getPrice();

        // Then
        assertThat(displayName).isEqualTo("Cola");
        assertThat(price).isEqualTo(1.50);
    }

    @Test
    @DisplayName("DIET_COLA has correct display name and price")
    void dietCola_withCorrectValues_setsCorrectDisplayNameAndPrice() {
        // Given
        Product dietCola = Product.DIET_COLA;

        // When
        String displayName = dietCola.getDisplayName();
        double price = dietCola.getPrice();

        // Then
        assertThat(displayName).isEqualTo("Diet Cola");
        assertThat(price).isEqualTo(1.75);
    }

    @Test
    @DisplayName("WATER has correct display name and price")
    void water_withCorrectValues_setsCorrectDisplayNameAndPrice() {
        // Given
        Product water = Product.WATER;

        // When
        String displayName = water.getDisplayName();
        double price = water.getPrice();

        // Then
        assertThat(displayName).isEqualTo("Water");
        assertThat(price).isEqualTo(1.25);
    }

    @Test
    @DisplayName("ORANGE_JUICE has correct display name and price")
    void orangeJuice_withCorrectValues_setsCorrectDisplayNameAndPrice() {
        // Given
        Product orangeJuice = Product.ORANGE_JUICE;

        // When
        String displayName = orangeJuice.getDisplayName();
        double price = orangeJuice.getPrice();

        // Then
        assertThat(displayName).isEqualTo("Orange Juice");
        assertThat(price).isEqualTo(2.00);
    }

    @Test
    @DisplayName("CHIPS has correct display name and price")
    void chips_withCorrectValues_setsCorrectDisplayNameAndPrice() {
        // Given
        Product chips = Product.CHIPS;

        // When
        String displayName = chips.getDisplayName();
        double price = chips.getPrice();

        // Then
        assertThat(displayName).isEqualTo("Chips");
        assertThat(price).isEqualTo(1.00);
    }

    @Test
    @DisplayName("CANDY_BAR has correct display name and price")
    void candyBar_withCorrectValues_setsCorrectDisplayNameAndPrice() {
        // Given
        Product candyBar = Product.CANDY_BAR;

        // When
        String displayName = candyBar.getDisplayName();
        double price = candyBar.getPrice();

        // Then
        assertThat(displayName).isEqualTo("Candy Bar");
        assertThat(price).isEqualTo(0.75);
    }

    @Test
    @DisplayName("GUM has correct display name and price")
    void gum_withCorrectValues_setsCorrectDisplayNameAndPrice() {
        // Given
        Product gum = Product.GUM;

        // When
        String displayName = gum.getDisplayName();
        double price = gum.getPrice();

        // Then
        assertThat(displayName).isEqualTo("Gum");
        assertThat(price).isEqualTo(0.50);
    }

    @Test
    @DisplayName("toString returns display name")
    void toString_returnsDisplayName() {
        // Given
        Product cola = Product.COLA;

        // When
        String stringRepresentation = cola.toString();

        // Then
        assertThat(stringRepresentation).isEqualTo("Cola");
    }
}