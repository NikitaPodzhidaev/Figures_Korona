package ru.shift;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.shift.geometry.GeometryFactory;
import ru.shift.geometry.GeometryFigure;
import ru.shift.io.*;

import java.io.IOException;
import java.util.Arrays;

import static ru.shift.geometry.LogCreateVisitor.GEOMETRY_LOG;

public class Main {
    public static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            Main.run(args);
        } catch (IllegalArgumentException e) {
            LOGGER.warn("Ошибка аргументов! {}", e.getMessage());
        } catch (IOException e) {
            LOGGER.error("Ошибка ввода-вывода! {}", e.getMessage());
        } catch (Exception e) {
            LOGGER.error("Некоторое исключение не было обработано! {} ", e.getMessage());
        }
    }

    private static void run(String[] args) throws IOException {
        LOGGER.info("Запуск программы. Исходные аргументы: {}", Arrays.toString(args));
        ParsedArgs parsedArgs = ArgumentParser.parseArgs(args);
        ValidatedArgs validatedArgs = ArgumentValidator.validateArgs(parsedArgs);

        GeometryObject geometryObject = InputFileReader.readFileInfo(validatedArgs.inputDir());
        LOGGER.info("Создан абстрактный геометрический объект с параметрами из файла: {}, {}", geometryObject.geometryString(),
                geometryObject.geometryParams().numbersParams());

        GeometryFigure geometryFigure = new GeometryFactory().create(geometryObject);
        LOGGER.info("Создана геометрическая фигура: {}", geometryFigure.accept(GEOMETRY_LOG));

        WriterRegistry outputWriter = new WriterRegistry();
        outputWriter.write(validatedArgs, geometryFigure);
    }
}
