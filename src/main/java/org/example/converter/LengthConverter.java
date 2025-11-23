package org.example.converter;

import org.example.exception.ImpossibleConvertationException;
import org.example.units.LengthUnit;

/**
 * Конвертер для длины
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class LengthConverter extends BaseConverter<LengthUnit> {
    private static final int METERS_IN_KILOMETER = 1000;
    private static final double METERS_IN_MILES = 1609.344;
    private static final String unitType = "length";

    public LengthConverter() {
        super(LengthUnit.class);
    }

    @Override
    protected double convertExecution(double value, String unitFrom, String unitTo) throws ImpossibleConvertationException {
        if (!isValuesAreConvertable(unitFrom, unitTo)) {
            throw new ImpossibleConvertationException(unitFrom, unitTo, unitType);
        }
        LengthUnit enumUnitFrom = LengthUnit.valueOf(unitFrom.toUpperCase());
        LengthUnit enumUnitTo = LengthUnit.valueOf(unitTo.toUpperCase());

        double metersValue = switch (enumUnitFrom) {
            case METER -> value;
            case KILOMETER -> value * METERS_IN_KILOMETER;
            case MILE -> value * METERS_IN_MILES;
        };

        return switch (enumUnitTo) {
            case METER -> metersValue;
            case KILOMETER -> metersValue / METERS_IN_KILOMETER;
            case MILE -> metersValue / METERS_IN_MILES;
        };
    }
}
