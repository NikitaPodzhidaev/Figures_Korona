package ru.shift.geometry;

public class RectangleValidator {

    private RectangleValidator() {
    }

    private static void validateAmountParameters(double[] parsedDoubleParameters) {
        if (parsedDoubleParameters.length != 2) {
            throw new IllegalArgumentException("Для прямоугольника нужны 2 параметра: длина, ширина");
        }
    }

    static void validateRectangleParameters(double[] parsedDoubleParameters) {
        validateAmountParameters(parsedDoubleParameters);
        double side1 = parsedDoubleParameters[0];
        double side2 = parsedDoubleParameters[1];
        if (side1 <= 0.0 || side2 <= 0.0) {
            throw new IllegalArgumentException("Значение одной из сторон меньше или равно нуля");
        }
    }
}
