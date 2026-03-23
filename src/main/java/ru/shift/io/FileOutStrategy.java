package ru.shift.io;

import ru.shift.Main;
import ru.shift.geometry.GeometryFigure;

import java.io.IOException;
import java.nio.file.Files;

public class FileOutStrategy implements WriteStrategy{

    @Override
    public void write(ValidatedArgs validatedArgs, GeometryFigure geometryFigure) throws IOException {
        try {
            Files.writeString(validatedArgs.outputDir(), geometryFigure.strFigureInfo());
            Main.LOGGER.info("Произведена запись в файл {}", validatedArgs.outputDir());
        } catch (IOException ie) {
            throw new IOException("Невозможна запись в данный файл");
        }
    }
}
