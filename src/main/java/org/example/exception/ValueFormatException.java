package org.example.exception;

/**
 * Исключение: число введено некорректно
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class ValueFormatException extends ConvertException {

    public static final String EXCEPTION_MESSAGE_TEMPLATE = "wrong value format: got %S expected {abc.xyz}";

    public ValueFormatException(String value) {
        super(EXCEPTION_MESSAGE_TEMPLATE, value);
    }
}
