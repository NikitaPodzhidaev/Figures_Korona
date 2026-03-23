package ru.shift.io;

import ru.shift.Main;
import ru.shift.geometry.GeometryFigure;

public class ConsoleOutStrategy implements WriteStrategy{

    @Override
    public void write(ValidatedArgs validatedArgs, GeometryFigure geometryFigure) {
        Main.LOGGER.info("Произведена запись в консоль");
        System.out.println(geometryFigure.strFigureInfo());
    }
}
