package com;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class PriceFormatter {

    private static final DecimalFormat FORMATTER;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setDecimalSeparator('.');
        symbols.setGroupingSeparator(',');
        FORMATTER = new DecimalFormat("#,##0.00", symbols);
    }

    // Форматирование цены с валютой
    public String formatPrice(double price, String currency) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        String formatted = FORMATTER.format(price);

        switch (currency) {
            case "USD":
                return "$" + formatted;
            case "EUR":
                return "€" + formatted;
            case "RUB":
                return formatted + " ₽";
            default:
                return formatted;
        }
    }

    // Обрезание до 2 знаков после запятой
    public double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}