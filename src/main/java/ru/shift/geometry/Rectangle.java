package ru.shift.geometry;

public class Rectangle extends GeometryFigure {
    private static final String RECTANGLE_TEMPLATE = """
                %s
                Длина диагонали: %.2f%s
                Длина (размер длинной стороны): %.2f%s
                Ширина (размер короткой стороны): %.2f%s""";
    private double diagonal;
    private double width;
    private double length;

    public Rectangle(GeometryParams geometryParams) {
        super(geometryParams);
        double[] doubleParams = geometryParams.numbersParams();
        RectangleValidator.validateRectangleParameters(doubleParams);
        this.figureType = "Прямоугольник";
        setWidthLength(doubleParams);
        calculateAllSizes();
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double getDiagonal() {
        return diagonal;
    }

    @Override
    protected void calculateArea() {
        area = round(width * length);
    }

    @Override
    protected void calculatePerimeter() {
        perimeter = round((width * 2) + (length * 2));
    }

    @Override
    public <T> T accept(FigureVisitor<T> v) {
        return v.visit(this);
    }

    private void calculateAllSizes() {
        calculateDiagonal();
        calculatePerimeter();
        calculateArea();
    }

    private void setWidthLength(double[] params) {
        if (params[0] > params[1]) {
            this.length = params[0];
            this.width = params[1];
        } else {
            this.length = params[1];
            this.width = params[0];
        }
    }

    private void calculateDiagonal() {
        diagonal = round(Math.sqrt(width * width + length * length));
    }

    @Override
    public String strFigureInfo() {
        return RECTANGLE_TEMPLATE.formatted(
                super.strFigureInfo(),
                getDiagonal(), MEASURE,
                getLength(), MEASURE,
                getWidth(), MEASURE
        );
    }

    static Rectangle of(GeometryParams geometryParams) {
        return new Rectangle(geometryParams);
    }
}
