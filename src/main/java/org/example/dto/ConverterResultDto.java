package org.example.dto;

/**
 *  Класс для передачи данных между controller и view, в классе реализовать builder
 *
 * @author Alexey Voynov
 * @since 23.11.2025
 */
public class ConverterResultDto {
    private final String unitFrom;
    private final String unitTo;
    private final double valueFrom;
    private final double valueTo;

    public String getUnitFrom() {
        return unitFrom;
    }

    public String getUnitTo() {
        return unitTo;
    }

    public double getValueFrom() {
        return valueFrom;
    }

    public double getValueTo() {
        return valueTo;
    }

    public ConverterResultDto(Builder builder) {
        this.unitFrom = builder.unitFrom;
        this.unitTo = builder.unitTo;
        this.valueFrom = builder.valueFrom;
        this.valueTo = builder.valueTo;
    }

    public static class Builder {
        private String unitFrom;
        private String unitTo;
        private double valueFrom;
        private double valueTo;

        public Builder setUnitFrom(String unitFrom) {
            this.unitFrom = unitFrom;
            return this;
        }

        public Builder setUnitTo(String unitTo) {
            this.unitTo = unitTo;
            return this;
        }

        public Builder setValueFrom(double valueFrom) {
            this.valueFrom = valueFrom;
            return this;
        }

        public Builder setValueTo(double valueTo) {
            this.valueTo = valueTo;
            return this;
        }

        public ConverterResultDto build() {
            return new ConverterResultDto(this);
        }
    }
}
