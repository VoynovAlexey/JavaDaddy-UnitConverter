package org.example.controller;

import org.example.converter.BaseConverter;
import org.example.converter.LengthConverter;
import org.example.converter.TemperatureConverter;
import org.example.converter.WeightConverter;
import org.example.dto.ConverterResultDto;
import org.example.exception.*;
import org.example.units.UnitCategory;


/**
 * Реализация контроллера
 *
 * @author Alexey Voynov
 * @since 20.11.2025
 */
public class ConverterController implements AbstractConverterController {

    @Override
    public ConverterResultDto convert(String request)
            throws CategoryException, UnitException, ValueFormatException, ImpossibleConvertationException {
        if (request.contains("exit")) {
            return null;
        }
        String[] requestSplited = request.split(" ");
        if (requestSplited.length != 4) {
            throw new InputFormatException();
        }
        try {
            String unitCategory = requestSplited[0];
            double value = Double.parseDouble(requestSplited[1]);
            String unitFrom = requestSplited[2];
            String unitTo = requestSplited[3];
            BaseConverter converter = selectConvertor(unitCategory);
            double conversionResult = converter.convert(value, unitFrom, unitTo);
            return new ConverterResultDto.Builder()
                    .setUnitFrom(unitFrom)
                    .setUnitTo(unitTo)
                    .setValueFrom(value)
                    .setValueTo(conversionResult)
                    .build();
        } catch (NumberFormatException e) {
            throw new ValueFormatException(requestSplited[1]);
        }
    }

    private BaseConverter selectConvertor(String unitCategoryString) throws CategoryException {
        try {
            UnitCategory unitCategory = UnitCategory.fromString(unitCategoryString);
            return switch (unitCategory) {
                case LENGTH -> new LengthConverter();
                case TEMPERATURE -> new TemperatureConverter();
                case WEIGHT -> new WeightConverter();
            };
        } catch (IllegalArgumentException e) {
            throw new CategoryException(unitCategoryString);
        }
    }
}
