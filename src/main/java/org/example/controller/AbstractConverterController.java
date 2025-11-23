package org.example.controller;

import org.example.dto.ConverterResultDto;
import org.example.exception.CategoryException;
import org.example.exception.ImpossibleConvertationException;
import org.example.exception.UnitException;
import org.example.exception.ValueFormatException;

/**
 * Абстаркция контроллера
 *
 * @author Alexey Voynov
 * @since 23.11.2025
 */
public interface AbstractConverterController {
    /**
     * Метод для конвертации, принимает стоку считанную с консоли
     * проводит конвертацию и возвращает ConverterResultDto с результатом конвертации
     */
    ConverterResultDto convert(String request)
            throws CategoryException, UnitException, ValueFormatException, ImpossibleConvertationException;
}
