package org.example.exception;

/**
 * Исключение: неверный формат входных данных
 *
 * @author Alexey Voynov
 * @since 23.11.2025
 */
public class InputFormatException extends CategoryException {

    private static final String EXCEPTION_MESSAGE_TEMPLATE = "wrong input, expected: {unit} {value} {unitFrom} {initTo}";

    public InputFormatException() {
        super(EXCEPTION_MESSAGE_TEMPLATE);
    }
}
