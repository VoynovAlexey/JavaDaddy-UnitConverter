package org.example.exception;

/**
 * Базовое исключение проекта
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class ConvertException extends Exception {
    public ConvertException(String message, Object... args) {
        super(message.formatted(args));
    }
}
