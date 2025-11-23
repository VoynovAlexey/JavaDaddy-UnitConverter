package org.example;

import org.example.controller.AbstractConverterController;
import org.example.dto.ConverterResultDto;
import org.example.exception.ConvertException;
import org.example.view.AbstractConverterView;

import java.util.Scanner;

/**
 * Класс получает на вход реализации контроллева и отображения, считывает строку с консоли, передает в контроллер
 * Отображение выводит результат обработки и ошибки
 *
 * @author Alexey Voynov
 * @since 23.11.2025
 */
public class ConverterRunner {

    public void run(AbstractConverterView view, AbstractConverterController controller) {
        Scanner scanner = new Scanner(System.in);
        view.printStart();
        while (true) {
            String input = scanner.nextLine();
            try {
                ConverterResultDto result = controller.convert(input);
                if (result == null) {
                    view.printExit();
                    break;
                }
                view.printResult(result);
            } catch (ConvertException e) {
                view.printError(e);
            }
        }
    }
}
