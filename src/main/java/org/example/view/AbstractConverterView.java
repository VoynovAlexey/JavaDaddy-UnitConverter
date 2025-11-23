package org.example.view;

import org.example.dto.ConverterResultDto;
import org.example.exception.ConvertException;

/**
 * Абстракция отображения
 *
 * @author Alexey Voynov
 * @since 23.11.2025
 */
public interface AbstractConverterView {

    void printResult(ConverterResultDto resultDto);

    void printError(ConvertException e);

    void printExit();

    void printStart();
}
