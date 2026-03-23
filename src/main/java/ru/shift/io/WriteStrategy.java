package ru.shift.io;

import ru.shift.geometry.GeometryFigure;

import java.io.IOException;

public interface WriteStrategy{
    void write(ValidatedArgs validatedArgs, GeometryFigure geometryFigure) throws IOException;
}
