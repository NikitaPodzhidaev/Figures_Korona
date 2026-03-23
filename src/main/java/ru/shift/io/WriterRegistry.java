package ru.shift.io;

import ru.shift.geometry.GeometryFigure;

import java.io.IOException;
import java.util.EnumMap;
import java.util.Objects;

public class WriterRegistry{
    private static final EnumMap<OutputTypes, WriteStrategy> mapTypePaths = new EnumMap<>(OutputTypes.class);
    WriteStrategy writeStrategy;


    public WriterRegistry(){
        mapTypePaths.put(OutputTypes.FILE, new FileOutStrategy());
        mapTypePaths.put(OutputTypes.CONSOLE, new ConsoleOutStrategy());
    }

    public void write(ValidatedArgs validatedArgs, GeometryFigure geometryFigure) throws IOException {
        OutputTypes writeType = validatedArgs.outputTypes();
        writeStrategy = mapTypePaths.get(writeType);
        Objects.requireNonNull(writeType, "Неизвестный тип вывода");
        writeStrategy.write(validatedArgs, geometryFigure);
    }
}
