package ru.shift.geometry;

public class Triangle extends GeometryFigure {
    private final static String TRIANGLE_TEMPLATE = """
            %s
            Сторона1: %.2f%s, противолежащий угол: %.2f%s
            Сторона2: %.2f%s, противолежащий угол: %.2f%s
            Сторона3: %.2f%s, противолежащий угол: %.2f%s""";
    /*
    поля для абстрактного треугольника с точками A,B,C;
    сторонами AB, BC, AC;
    углами: alpha - напротив AB, delta - напротив BC, gamma - напротив AC
     */
    private final double lenAB;
    private final double lenBC;
    private final double lenAC;
    private double alphaSize;
    private double deltaSize;
    private double gammaSize;


    public Triangle(GeometryParams geometryParams) {
        super(geometryParams);

        //локальная переменная выходит дешевле, чем взять копию 4+ раза
        double[] doubleParams = geometryParams.numbersParams();
        TriangleValidator.validateTriangleParameters(doubleParams);

        this.figureType = "Треугольник";
        this.lenAB = doubleParams[0];
        this.lenBC = doubleParams[1];
        this.lenAC = doubleParams[2];
        calculateAllSizes();
    }

    private void calculateAllSizes() {
        calculatePerimeter();
        calculateArea();
        alphaSize = calculateCornerSize(lenAB, lenBC, lenAC);
        deltaSize = calculateCornerSize(lenBC, lenAC, lenAB);
        gammaSize = calculateCornerSize(lenAC, lenAB, lenBC);
    }

    private double calculateCornerSize(double firstLen, double secondLen, double thirdLen) {
        double cosValue = (firstLen * firstLen + thirdLen * thirdLen - secondLen * secondLen)
                / (2 * firstLen * thirdLen);

        return round(Math.toDegrees(Math.acos(cosValue)));
    }


    /*
    вычисление площади по формуле Герона: S = sqrt(p * (p-a) * (p-b) * (p-c)), где:
    p - полупериметр треугольника
    a - длина первой стороны, b - длина второй стороны, c - длина третьей стороны
     */
    @Override
    protected void calculateArea() {
        double halfPerimeter = perimeter / 2.0;
        area = round(Math.sqrt(halfPerimeter * (halfPerimeter - lenAB) * (halfPerimeter - lenBC)
                * (halfPerimeter - lenAC)));
    }

    // вычисление периметра треугольника: сумма длин всех сторон
    @Override
    protected void calculatePerimeter() {
        perimeter = round(lenAB + lenBC + lenAC);
    }

    @Override
    public <T> T accept(FigureVisitor<T> v) {
        return v.visit(this);
    }

    public double getAlphaSize() {
        return alphaSize;
    }

    public double getDeltaSize() {
        return deltaSize;
    }

    public double getGammaSize() {
        return gammaSize;
    }

    public double getLenAB() {
        return lenAB;
    }

    public double getLenAC() {
        return lenAC;
    }

    public double getLenBC() {
        return lenBC;
    }

    static Triangle of(GeometryParams geometryParams) {
        return new Triangle(geometryParams);
    }

    @Override
    public String strFigureInfo() {
        return TRIANGLE_TEMPLATE.formatted(
                super.strFigureInfo(),
                getLenAB(), MEASURE, getAlphaSize(), CORNER_MEASURE,
                getLenBC(), MEASURE, getDeltaSize(), CORNER_MEASURE,
                getLenAC(), MEASURE, getGammaSize(), CORNER_MEASURE);
    }
}
