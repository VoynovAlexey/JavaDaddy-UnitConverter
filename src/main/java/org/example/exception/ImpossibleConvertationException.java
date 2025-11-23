package org.example.exception;

/**
 * Исключение: величины относятся к разным категориям
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class ImpossibleConvertationException extends ConvertException {

    private static final String EXCEPTION_MESSAGE_TEMPLATE = "%s and %s should be %s units";

    public ImpossibleConvertationException(String unitFrom, String unitTo, String unitType) {
        super(EXCEPTION_MESSAGE_TEMPLATE, unitFrom, unitTo, unitType);
    }
}
