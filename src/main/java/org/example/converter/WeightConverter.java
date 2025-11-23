package org.example.converter;

import org.example.exception.ImpossibleConvertationException;
import org.example.units.WeightUnit;

/**
 * Конвертер для веса
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class WeightConverter extends BaseConverter<WeightUnit> {

    private static final double KILOGRAMS_TO_POUNDS = 2.20462;
    private static final double KILOGRAMS_TO_OUNCES = 35.274;
    private static final String unitType = "weight";

    public WeightConverter() {
        super(WeightUnit.class);
    }

    @Override
    protected double convertExecution(double value, String unitFrom, String unitTo) throws ImpossibleConvertationException {
        if (!isValuesAreConvertable(unitFrom, unitTo)) {
            throw new ImpossibleConvertationException(unitFrom, unitTo, unitType);
        }
        WeightUnit enumUnitFrom = WeightUnit.valueOf(unitFrom.toUpperCase());
        WeightUnit enumUnitTo = WeightUnit.valueOf(unitTo.toUpperCase());

        // Переводим в килограммы
        double kilogramsValue = switch (enumUnitFrom) {
            case KILOGRAM -> value;
            case POUND -> value / KILOGRAMS_TO_POUNDS;
            case OUNCES -> value / KILOGRAMS_TO_OUNCES;
        };

        // Из килограммов в целевую величину
        return switch (enumUnitTo) {
            case KILOGRAM -> kilogramsValue;
            case POUND -> kilogramsValue * KILOGRAMS_TO_POUNDS;
            case OUNCES -> kilogramsValue * KILOGRAMS_TO_OUNCES;
        };
    }
}
