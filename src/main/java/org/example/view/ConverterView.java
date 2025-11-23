package org.example.view;

import org.example.dto.ConverterResultDto;
import org.example.exception.ConvertException;
import org.example.units.LengthUnit;
import org.example.units.TemperatureUnit;
import org.example.units.UnitConverterUtils;
import org.example.units.WeightUnit;

/**
 * Реализация отображения
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class ConverterView implements AbstractConverterView {

    @Override
    public void printResult(ConverterResultDto resultDto) {
        print("%.2f %s = %.2f %s".formatted(
                resultDto.getValueFrom(), resultDto.getUnitFrom(), resultDto.getValueTo(), resultDto.getUnitTo()
        ));
    }

    @Override
    public void printError(ConvertException e) {
        print("ERROR: %s %s".formatted(e.getClass().getName(), e.getMessage()));
    }

    @Override
    public void printExit() {
        print("Program stopping...");
    }

    @Override
    public void printStart() {
        print("Hello! It`s unit converter");
        print("Avaiable category: length, temperature, weight");
        printUnits("Avaiable length unit:", LengthUnit.class);
        printUnits("Avaiable temperature unit:", TemperatureUnit.class);
        printUnits("Avaiable weight unit:", WeightUnit.class);
        print("Using example: length 10 meter kilometer");
        print("Type \"exit\" to quit converter");
    }

    private <E extends Enum<E>> void printUnits(String msg, Class<E> enumType) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] unitTypes = UnitConverterUtils.getEnumValuesAsArrayInLowerCase(enumType);
        for (String unitType : unitTypes) {
            stringBuilder.append(" ");
            stringBuilder.append(unitType);
        }
        print(msg + stringBuilder);
    }

    private void print(String msg) {
        System.out.println(msg);
    }
}
