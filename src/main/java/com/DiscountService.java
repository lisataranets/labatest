package com;

import com.UserValidator;
import com.DiscountCalculator;
import com.PriceFormatter;

public class DiscountService {
    //изменение
    private final UserValidator userValidator;
    private final DiscountCalculator discountCalculator;
    private final PriceFormatter priceFormatter;

    public DiscountService() {
        this.userValidator = new UserValidator();
        this.discountCalculator = new DiscountCalculator();
        this.priceFormatter = new PriceFormatter();
    }

    // Главный бизнес-метод: получить финальную цену со скидкой
    public String getFinalPriceWithDiscount(int userId, boolean isRegistered,
                                            int loyaltyPoints, double orderAmount,
                                            String currency) {

        // Проверка через Модуль А
        if (!userValidator.isEligibleForDiscount(userId, isRegistered, loyaltyPoints)) {
            return priceFormatter.formatPrice(orderAmount, currency);
        }

        // Получение уровня через Модуль А
        String userTier = userValidator.getUserTier(loyaltyPoints);

        // Расчёт скидки через Модуль Б
        double discountPercent = discountCalculator.calculateDiscount(orderAmount, userTier);

        // Расчёт финальной цены через Модуль Б
        double finalPrice = discountCalculator.calculateFinalPrice(orderAmount, discountPercent);

        // Округление через Модуль В
        finalPrice = priceFormatter.roundToTwoDecimals(finalPrice);

        // Форматирование через Модуль В
        return priceFormatter.formatPrice(finalPrice, currency);
    }
}