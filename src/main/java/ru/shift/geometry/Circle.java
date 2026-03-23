package ru.shift.geometry;

public class Circle extends GeometryFigure {
    private final static String CIRCLE_TEMPLATE = """
                %s
                Радиус: %.2f%s
                Диаметр: %.2f%s""";
    private final double radius;
    private double diameter;

    public Circle(GeometryParams geometryParams) {
        super(geometryParams);
        CircleValidator.validateCircleParameters(geometryParams.numbersParams());
        this.figureType = "Круг";
        this.radius = geometryParams.getFromNums(0);
        calculateAllSizes();
    }

    protected void calculateAllSizes() {
        calculateDiameter();
        calculateArea();
        calculatePerimeter();
    }

    protected void calculateDiameter() {
        diameter = round(radius * 2);
    }

    @Override
    protected void calculateArea() {
        area = round(Math.PI * radius * radius);
    }

    @Override
    protected void calculatePerimeter() {
        perimeter = round(Math.PI * diameter);
    }

    @Override
    public <T> T accept(FigureVisitor<T> v) {
        return v.visit(this);
    }

    public double getRadius() {
        return radius;
    }

    public double getDiameter() {
        return diameter;
    }

    static Circle of(GeometryParams geometryParams) {
        return new Circle(geometryParams);
    }

    @Override
    public String strFigureInfo() {
        return CIRCLE_TEMPLATE.formatted(
                super.strFigureInfo(),
                getRadius(), MEASURE,
                getDiameter(), MEASURE);
    }


}
