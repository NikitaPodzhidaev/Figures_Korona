package ru.shift.geometry;

public abstract class GeometryFigure {

    // общая константа-шаблон для вывода
    protected final static String COMMON_TEMPLATE = """
            Тип фигуры: %s
            Площадь: %.2f%s
            Периметр: %.2f%s""";
    protected final static String MEASURE = " мм.";
    protected final static String SQUARE_MEASURE = " кв.мм.";
    protected final static String CORNER_MEASURE = " гр.";

    protected double area;
    protected double perimeter;
    protected String figureType;

    public double getArea() {
        return area;
    }

    public String getFigureType() {
        return figureType;
    }

    public double getPerimeter() {
        return perimeter;
    }

    public double round(double value) {
        double scale = 10 * 10; // 10^2 => на 2 знака после запятой
        return Math.floor(value * scale) / scale;
    }

    protected GeometryFigure(GeometryParams geometryParams) {
        if (geometryParams.isNumsEmpty()) {
            throw new IllegalArgumentException("Для фигуры указаны 0 параметров");
        }
    }

    public String strFigureInfo() {
        return COMMON_TEMPLATE.formatted(
                getFigureType(),
                getArea(), SQUARE_MEASURE,
                getPerimeter(), MEASURE);
    }

    protected abstract void calculateArea();

    protected abstract void calculatePerimeter();

    public abstract <T> T accept(FigureVisitor<T> v);

}
