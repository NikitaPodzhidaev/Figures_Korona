package ru.shift.geometry;

public class TriangleValidator {

    private TriangleValidator() {
    }

    /* валидация треугольника имеет 2 краевые ситуации:
    1. если длина(ы) сторона(ы) меньше или равны нулю
    2. по теореме о неравенстве треугольника: длина любой стороны меньше сумм длин двух других сторон.
    Соответственно, если по теореме не подходит, то вписаны случайные значения, и фигура не является треугольником.
     */
    private static void validateAmountParameters(double[] parsedDoubleParameters) {
        if (parsedDoubleParameters.length != 3) {
            throw new IllegalArgumentException("Для треугольника нужно 3 параметра: сторона1, сторона2, сторона3");
        }
    }

    static void validateTriangleParameters(double[] parsedDoubleParameters) {
        validateAmountParameters(parsedDoubleParameters);
        double side1 = parsedDoubleParameters[0];
        double side2 = parsedDoubleParameters[1];
        double side3 = parsedDoubleParameters[2];
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new IllegalArgumentException("Одна из сторон треугольника меньше или равна нулю");
        }
        if (side1 > side2 + side3 || side2 > side1 + side3 || side3 > side1 + side2) {
            throw new IllegalArgumentException("Данные стороны не могут образовать треугольник по теореме треугольника");
        }
    }
}
