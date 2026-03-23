package ru.shift.geometry;

public class CircleValidator {
    private CircleValidator(){}
    private static void validateAmountParameters(double[] parsedDoubleParameters){
        if(parsedDoubleParameters.length != 1){
            throw new IllegalArgumentException("Для круга должен быть 1 параметр: радиус");
        }
    }

    // круг принимает только радиус, соответственно валидируем, не является ли радиус меньше-равно нулю
    static void validateCircleParameters(double[] parsedDoubleParameters){
        validateAmountParameters(parsedDoubleParameters);
        if(parsedDoubleParameters[0] <= 0.0){
            throw new IllegalArgumentException("Значение радиуса меньше или равно нулю");
        }
    }

}
