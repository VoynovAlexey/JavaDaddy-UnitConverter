package org.example.exception;

import static org.example.units.UnitCategory.*;

/**
 * Исключение: категория величины не обрабатывается конвертером
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class CategoryException extends ConvertException {


    private static final String EXCEPTION_MESSAGE_TEMPLATE = "wrong category, expected on of {%s, %s, %s}, got: %s";

    public CategoryException(String unitCategory) {
        super(
                EXCEPTION_MESSAGE_TEMPLATE,
                LENGTH.toString().toLowerCase(),
                TEMPERATURE.toString().toLowerCase(),
                WEIGHT.toString().toLowerCase(),
                unitCategory
        );
    }
}
