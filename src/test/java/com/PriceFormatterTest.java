package com;

import org.junit.jupiter.api.*;
import static org.assertj.core.api.Assertions.*;

class PriceFormatterTest {

    private PriceFormatter priceFormatter;

    @BeforeEach
    void setUp() {
        priceFormatter = new PriceFormatter();
    }

    @Test
    @DisplayName("Форматирование USD")
    void testFormatPrice_USD() {
        String result = priceFormatter.formatPrice(1234.56, "USD");
        assertThat(result).isEqualTo("$1,234.56");
    }

    @Test
    @DisplayName("Форматирование EUR")
    void testFormatPrice_EUR() {
        String result = priceFormatter.formatPrice(1234.56, "EUR");
        assertThat(result).isEqualTo("€1,234.56");
    }

    @Test
    @DisplayName("Форматирование RUB")
    void testFormatPrice_RUB() {
        String result = priceFormatter.formatPrice(1234.56, "RUB");
        assertThat(result).isEqualTo("1,234.56 ₽");
    }

    @Test
    @DisplayName("Отрицательная цена вызывает исключение")
    void testFormatPrice_NegativePrice() {
        assertThatThrownBy(() -> priceFormatter.formatPrice(-100, "USD"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Price cannot be negative");
    }

    @Test
    @DisplayName("Округление до 2 знаков")
    void testRoundToTwoDecimals() {
        double result = priceFormatter.roundToTwoDecimals(10.9999);
        assertThat(result).isEqualTo(11.00);
    }

    @Test
    @DisplayName("Округление вниз")
    void testRoundToTwoDecimals_Down() {
        double result = priceFormatter.roundToTwoDecimals(10.994);
        assertThat(result).isEqualTo(10.99);
    }
}