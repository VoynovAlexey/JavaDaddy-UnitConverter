package org.example.units;

/**
 * Перечисление с типами величин
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public enum UnitCategory {
    LENGTH,
    TEMPERATURE,
    WEIGHT;

    public static UnitCategory fromString(String value) {
        return UnitCategory.valueOf(value.toUpperCase());
    }
}
