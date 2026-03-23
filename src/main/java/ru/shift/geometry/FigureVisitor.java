package ru.shift.geometry;

public interface FigureVisitor<T>{
    T visit(Circle circle);
    T visit(Triangle triangle);
    T visit(Rectangle rectangle);
}
