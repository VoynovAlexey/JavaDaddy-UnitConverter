| Category and Input                | Output (Example)                    |
|---------------------------------|-------------------------------------|
| temperature 0 celsius kelvin     | 0.00 CELSIUS = 273.15 KELVIN  +     |
| temperature 273 kelvin celsius   | 273.00 KELVIN = -0.15 CELSIUS  +    |
| temperature 0 celsius fahrenheit | 0.00 CELSIUS = 32.00 FAHRENHEIT +   |
| temperature 32 fahrenheit celsius| 32.00 FAHRENHEIT = 0.00 CELSIUS  +  |
| length 5 mile kilometer          | 5.00 MILE = 8.05 KILOMETER        + |
| length 1 kilometer mile          | 1.00 KILOMETER = 0.62 MILE       +  |
| weight 1 kilogram pound          | 1.00 KILOGRAM = 2.20 POUND       +  |
| weight 16 ounces pound           | 16.00 OUNCES = 1.00 POUND        +  |

<!-- Negative / edge cases (no output required) -->

| Category and Input        | Notes                                                                                                                     |
|---------------------------|---------------------------------------------------------------------------------------------------------------------------|
| number abc kilogram pound | ERROR: org.example.exception.ValueFormatException wrong value format: got ABC expected {abc.xyz}                        + |
| length 5 celsius meter    | ERROR: org.example.exception.ImpossibleConvertationException celsius and meter should be length units                  +  |
| length 5 qwe meter        | ERROR: org.example.exception.UnitException qwe is not a correct unit                                                   +  |                    |
| length 5.h qwe meter      | ERROR: org.example.exception.UnitException qwe is not a correct unit                                                   +  |
