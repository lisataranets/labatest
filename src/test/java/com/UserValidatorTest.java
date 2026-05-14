package com;

import org.junit.jupiter.api.*;
import static org.assertj.core.api.Assertions.*;

class UserValidatorTest {

    private UserValidator userValidator;

    @BeforeEach
    void setUp() {
        userValidator = new UserValidator();
    }

    @Test
    @DisplayName("Пользователь со всеми условиями получает скидку")
    void testIsEligibleForDiscount_AllConditionsMet() {
        boolean result = userValidator.isEligibleForDiscount(1, true, 150);
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("Незарегистрированный пользователь не получает скидку")
    void testIsEligibleForDiscount_NotRegistered() {
        boolean result = userValidator.isEligibleForDiscount(1, false, 150);
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("Пользователь с недостаточными баллами не получает скидку")
    void testIsEligibleForDiscount_LowLoyaltyPoints() {
        boolean result = userValidator.isEligibleForDiscount(1, true, 50);
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("Невалидный ID пользователя")
    void testIsEligibleForDiscount_InvalidUserId() {
        boolean result = userValidator.isEligibleForDiscount(-1, true, 150);
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("Определение уровня GOLD")
    void testGetUserTier_Gold() {
        String tier = userValidator.getUserTier(1500);
        assertThat(tier).isEqualTo("GOLD");
    }

    @Test
    @DisplayName("Определение уровня SILVER")
    void testGetUserTier_Silver() {
        String tier = userValidator.getUserTier(750);
        assertThat(tier).isEqualTo("SILVER");
    }

    @Test
    @DisplayName("Определение уровня BRONZE")
    void testGetUserTier_Bronze() {
        String tier = userValidator.getUserTier(200);
        assertThat(tier).isEqualTo("BRONZE");
    }

    @Test
    @DisplayName("Определение уровня BASIC")
    void testGetUserTier_Basic() {
        String tier = userValidator.getUserTier(50);
        assertThat(tier).isEqualTo("BASIC");
    }
}