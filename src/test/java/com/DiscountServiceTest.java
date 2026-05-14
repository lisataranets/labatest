package com;

import org.junit.jupiter.api.*;
import static org.assertj.core.api.Assertions.*;

class DiscountServiceTest {

    private DiscountService discountService;

    @BeforeEach
    void setUp() {
        discountService = new DiscountService();
    }

    @Test
    @DisplayName("Интеграционный тест: GOLD пользователь с большим заказом")
    void testGetFinalPriceWithDiscount_GoldUserLargeOrder() {
        String result = discountService.getFinalPriceWithDiscount(
                1, true, 1500, 10000, "USD");
        assertThat(result).isEqualTo("$8,000.00"); // 20% скидка
    }

    @Test
    @DisplayName("Интеграционный тест: BASIC пользователь без скидки")
    void testGetFinalPriceWithDiscount_BasicUserNoDiscount() {
        String result = discountService.getFinalPriceWithDiscount(
                1, true, 50, 1000, "EUR");
        assertThat(result).isEqualTo("€1,000.00");
    }

    @Test
    @DisplayName("Интеграционный тест: Незарегистрированный пользователь")
    void testGetFinalPriceWithDiscount_UnregisteredUser() {
        String result = discountService.getFinalPriceWithDiscount(
                1, false, 500, 1000, "RUB");
        assertThat(result).isEqualTo("1,000.00 ₽");
    }

    @Test
    @DisplayName("Интеграционный тест: SILVER пользователь с заказом 5000")
    void testGetFinalPriceWithDiscount_SilverUserMidOrder() {
        String result = discountService.getFinalPriceWithDiscount(
                1, true, 600, 5000, "USD");
        // 10% базовых + 2% за заказ > 5000 = 12%
        assertThat(result).isEqualTo("$4,400.00");
    }
}