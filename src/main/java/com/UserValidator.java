package com;

public class UserValidator {

    // Проверка, имеет ли пользователь право на скидку
    public boolean isEligibleForDiscount(int userId, boolean isRegistered, int loyaltyPoints) {
        if (userId <= 0) {
            return false;
        }
        if (!isRegistered) {
            return false;
        }
        return loyaltyPoints >= 100;
    }

    // Получение уровня пользователя
    public String getUserTier(int loyaltyPoints) {
        if (loyaltyPoints >= 1000) {
            return "GOLD";
        } else if (loyaltyPoints >= 500) {
            return "SILVER";
        } else if (loyaltyPoints >= 100) {
            return "BRONZE";
        } else {
            return "BASIC";
        }
    }
}