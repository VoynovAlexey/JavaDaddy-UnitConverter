package org.example.units;

import java.util.Arrays;

/**
 * Утилитарные методы всего проекта
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class UnitConverterUtils {

    /**
     * Проверяет содержит ли массив значение
     */
    public static <T> boolean contains(T[] array, T value) {
        for (T element : array) {
            if (element.equals(value)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Склеиваем 2 массива дженериков
     */
    public static <T> T[] concatArrays(T[] arr1, T[] arr2) {
        int size = arr1.length + arr2.length;
        T[] result = Arrays.copyOf(arr1, size);
        System.arraycopy(arr2, 0, result, arr1.length, arr2.length);
        return result;
    }

    /**
     * @return массив всех возможных величин
     */
    public static String[] getAllUnitNamesArray() {
        String[] unitNamesArray = getEnumValuesAsArray(LengthUnit.class);
        unitNamesArray = concatArrays(unitNamesArray, getEnumValuesAsArray(TemperatureUnit.class));
        return concatArrays(unitNamesArray, getEnumValuesAsArray(WeightUnit.class));
    }

    /**
     * @return массив строковых представлений констант из enum в upper case
     */
    public static <E extends Enum<E>> String[] getEnumValuesAsArray(Class<E> enumType) {
        return Arrays.stream(enumType.getEnumConstants())
                .map(it -> it.name().toUpperCase())
                .toArray(String[]::new);
    }

    /**
     * @return массив строковых представлений констант из enum в lower case
     */
    public static <E extends Enum<E>> String[] getEnumValuesAsArrayInLowerCase(Class<E> enumType) {
        return Arrays.stream(getEnumValuesAsArray(enumType))
                .map(String::toLowerCase)
                .toArray(String[]::new);
    }
}
