package com;

public class DiscountCalculator {

    // Расчёт скидки в зависимости от суммы и уровня пользователя
    public double calculateDiscount(double orderAmount, String userTier) {
        if (orderAmount <= 0) {
            return 0;
        }

        double baseDiscount = 0;

        switch (userTier) {
            case "GOLD":
                baseDiscount = 15;
                break;
            case "SILVER":
                baseDiscount = 10;
                break;
            case "BRONZE":
                baseDiscount = 5;
                break;
            default:
                baseDiscount = 0;
        }

        // Дополнительная скидка при большой сумме заказа
        if (orderAmount > 10000) {
            baseDiscount += 5;
        } else if (orderAmount > 5000) {
            baseDiscount += 2;
        }

        return Math.min(baseDiscount, 30); // Максимум 30%
    }

    // Расчёт итоговой суммы с учётом скидки
    public double calculateFinalPrice(double orderAmount, double discountPercent) {
        if (orderAmount <= 0) {
            return 0;
        }
        return orderAmount * (100 - discountPercent) / 100;
    }
}