package com;

import org.junit.jupiter.api.*;
import static org.assertj.core.api.Assertions.*;

class DiscountCalculatorTest {

    private DiscountCalculator discountCalculator;

    @BeforeEach
    void setUp() {
        discountCalculator = new DiscountCalculator();
    }

    @Test
    @DisplayName("GOLD уровень получает 15% скидки")
    void testCalculateDiscount_Gold() {
        double discount = discountCalculator.calculateDiscount(1000, "GOLD");
        assertThat(discount).isEqualTo(15);
    }

    @Test
    @DisplayName("SILVER уровень получает 10% скидки")
    void testCalculateDiscount_Silver() {
        double discount = discountCalculator.calculateDiscount(1000, "SILVER");
        assertThat(discount).isEqualTo(10);
    }

    @Test
    @DisplayName("BRONZE уровень получает 5% скидки")
    void testCalculateDiscount_Bronze() {
        double discount = discountCalculator.calculateDiscount(1000, "BRONZE");
        assertThat(discount).isEqualTo(5);
    }

    @Test
    @DisplayName("BASIC уровень не получает скидки")
    void testCalculateDiscount_Basic() {
        double discount = discountCalculator.calculateDiscount(1000, "BASIC");
        assertThat(discount).isEqualTo(0);
    }

    @Test
    @DisplayName("Дополнительная скидка при заказе > 10000")
    void testCalculateDiscount_LargeOrderGold() {
        double discount = discountCalculator.calculateDiscount(15000, "GOLD");
        assertThat(discount).isEqualTo(20); // 15 + 5
    }

    @Test
    @DisplayName("Максимальная скидка не превышает 30%")
    void testCalculateDiscount_MaxLimit() {
        double discount = discountCalculator.calculateDiscount(50000, "GOLD");
        assertThat(discount).isEqualTo(30); // Должен быть ограничен 30
    }

    @Test
    @DisplayName("Нулевая сумма заказа")
    void testCalculateDiscount_ZeroOrder() {
        double discount = discountCalculator.calculateDiscount(0, "GOLD");
        assertThat(discount).isEqualTo(0);
    }

    @Test
    @DisplayName("Расчёт финальной цены с 15% скидкой")
    void testCalculateFinalPrice_With15PercentDiscount() {
        double finalPrice = discountCalculator.calculateFinalPrice(1000, 15);
        assertThat(finalPrice).isEqualTo(850);
    }

    @Test
    @DisplayName("Расчёт финальной цены без скидки")
    void testCalculateFinalPrice_NoDiscount() {
        double finalPrice = discountCalculator.calculateFinalPrice(1000, 0);
        assertThat(finalPrice).isEqualTo(1000);
    }
}