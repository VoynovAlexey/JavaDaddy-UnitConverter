package org.example.converter;

import org.example.exception.ImpossibleConvertationException;
import org.example.units.TemperatureUnit;

/**
 * Конвертер для температуры
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class TemperatureConverter extends BaseConverter<TemperatureUnit> {
    private static final double CELSIUS_TO_KELVIN = 273.15;
    private static final double CELSIUS_TO_FAHRENHEIT_MULTIPLIER = (double) 9 / 5;
    private static final int CELSIUS_TO_FAHRENHEIT_ADDITIONAL = 32;
    private static final String unitType = "temperature";

    public TemperatureConverter() {
        super(TemperatureUnit.class);
    }

    @Override
    protected double convertExecution(double value, String unitFrom, String unitTo) throws ImpossibleConvertationException {
        if (!isValuesAreConvertable(unitFrom, unitTo)) {
            throw new ImpossibleConvertationException(unitFrom, unitTo, unitType);
        }
        TemperatureUnit enumUnitFrom = TemperatureUnit.valueOf(unitFrom.toUpperCase());
        TemperatureUnit enumUnitTo = TemperatureUnit.valueOf(unitTo.toUpperCase());

        double celsiusValue = switch (enumUnitFrom) {
            case CELSIUS -> value;
            case FAHRENHEIT -> fahrenheitToCelsius(value);
            case KELVIN -> value - CELSIUS_TO_KELVIN;
        };

        return switch (enumUnitTo) {
            case CELSIUS -> celsiusValue;
            case FAHRENHEIT -> celsiusToFahrenheit(celsiusValue);
            case KELVIN -> celsiusValue + CELSIUS_TO_KELVIN;
        };
    }

    private double celsiusToFahrenheit(double value) {
        return value * CELSIUS_TO_FAHRENHEIT_MULTIPLIER + CELSIUS_TO_FAHRENHEIT_ADDITIONAL;
    }

    private double fahrenheitToCelsius(double value) {
        return (value - CELSIUS_TO_FAHRENHEIT_ADDITIONAL) / CELSIUS_TO_FAHRENHEIT_MULTIPLIER;
    }
}
