package org.example.exception;

/**
 * Исключение: величина не обрабатывается конвертером
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class UnitException extends ConvertException {

    private static final String EXCEPTION_MESSAGE_TEMPLATE = "%s is not a correct unit";

    public UnitException(String unitType) {
        super(EXCEPTION_MESSAGE_TEMPLATE, unitType);
    }
}
