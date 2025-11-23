package org.example;

import org.example.controller.AbstractConverterController;
import org.example.controller.ConverterController;
import org.example.view.AbstractConverterView;
import org.example.view.ConverterView;

/**
 * Запуск Программы
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */

public class Main {
    public static void main(String[] args) {
        AbstractConverterController controller = new ConverterController();
        AbstractConverterView view = new ConverterView();
        ConverterRunner runner = new ConverterRunner();
        runner.run(view, controller);
    }
}