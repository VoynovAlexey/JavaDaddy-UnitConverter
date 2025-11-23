package org.example.converter;

import org.example.exception.ImpossibleConvertationException;
import org.example.exception.UnitException;
import org.example.units.UnitConverterUtils;

import static org.example.units.UnitConverterUtils.contains;
import static org.example.units.UnitConverterUtils.getAllUnitNamesArray;

/**
 * Абстрактный класс конвертера
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public abstract class BaseConverter<T extends Enum<T>> {

    private final String[] UNIT_ARRAYS_NAMES;
    private final Class<T> UNIT_TYPE_ENUM;

    public BaseConverter(Class<T> unitTypeEnum) {
        UNIT_ARRAYS_NAMES = getAllUnitNamesArray();
        UNIT_TYPE_ENUM = unitTypeEnum;
    }

    /**
     * Конвертация величин с предобработкой
     */
    public double convert(double value, String unitFrom, String unitTo)
            throws ImpossibleConvertationException, UnitException {
        checkArrayContainsValue(UNIT_ARRAYS_NAMES, unitFrom);
        checkArrayContainsValue(UNIT_ARRAYS_NAMES, unitTo);
        return convertExecution(value, unitFrom, unitTo);
    }

    /**
     * Проверяет что оба значения относятся к тому же enum, который указан в объявлении класса
     */
    protected boolean isValuesAreConvertable(String unitFrom, String unitTo) {
        String[] unitNames = UnitConverterUtils.getEnumValuesAsArray(UNIT_TYPE_ENUM);
        boolean containsFrom = false;
        boolean containsTo = false;
        for (String unitName : unitNames) {
            if (unitName.equalsIgnoreCase(unitFrom)) {
                containsFrom = true;
            }
            if (unitName.equalsIgnoreCase(unitTo)) {
                containsTo = true;
            }
        }
        return containsFrom && containsTo;
    }

    /**
     * Конкретная реализация конвертаци
     */
    protected abstract double convertExecution(double value, String unitFrom, String unitTo)
            throws ImpossibleConvertationException;

    /**
     * Проверяет есть ли в массиве значение
     */
    private void checkArrayContainsValue(String[] array, String value) throws UnitException {
        if (!contains(array, value.toUpperCase())) {
            throw new UnitException(value);
        }
    }
}
