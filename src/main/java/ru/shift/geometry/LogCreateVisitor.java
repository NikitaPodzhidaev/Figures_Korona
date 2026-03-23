package ru.shift.geometry;

import java.util.Map;

public class LogCreateVisitor implements FigureVisitor<Map<String, Object>>{
    public static final LogCreateVisitor GEOMETRY_LOG = new LogCreateVisitor();

    @Override
    public Map<String, Object> visit(Circle circle) {
        return Map.of(
                "тип", circle.getFigureType(),
                "площадь", circle.getArea(),
                "периметр", circle.getPerimeter(),
                "радиус", circle.getRadius(),
                "диаметр", circle.getDiameter()
        );
    }

    @Override
    public Map<String, Object> visit(Triangle triangle) {
        return Map.of(
                "тип", triangle.getFigureType(),
                "площадь", triangle.getArea(),
                "периметр", triangle.getPerimeter(),
                "сторона1", triangle.getLenAB(),
                "сторона2", triangle.getLenBC(),
                "сторона3", triangle.getLenAC(),
                "угол1", triangle.getAlphaSize(),
                "угол2", triangle.getDeltaSize(),
                "угол3", triangle.getGammaSize()
        );
    }

    @Override
    public Map<String, Object> visit(Rectangle rectangle) {
        return Map.of(
                "тип", rectangle.getFigureType(),
                "площадь", rectangle.getArea(),
                "периметр", rectangle.getPerimeter(),
                "длина", rectangle.getLength(),
                "ширина", rectangle.getWidth(),
                "диагональ", rectangle.getDiagonal()
        );
    }
}
