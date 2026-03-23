package ru.shift.io;

import ru.shift.geometry.GeometryParams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;


public class InputFileReader {

    private InputFileReader() {
    }

    // метод возвращает геометрический объект исходя из считанных данных с файла
    public static GeometryObject readFileInfo(Path inputDir) throws IOException {

        List<String> fileContainer = openReadFile(inputDir);

        if (fileContainer.size() != 2) {
            throw new IllegalArgumentException("В файле не содержатся не две необходимые строки со значениями");
        }

        String geometryString = fileContainer.get(0); // первый параметр из файла - фигура
        String figureParameters = fileContainer.get(1); // второй параметр из файла - параметры фигуры

        String[] splitFigureParameters = figureParameters.trim().split("\\s+");

        try {
            double[] numsParams = Arrays.stream(splitFigureParameters)
                    .mapToDouble(Double::parseDouble)
                    .toArray();
            return new GeometryObject(geometryString, new GeometryParams(numsParams));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Невозможно пропарсить строку параметров в числа");
        } catch (NullPointerException e) {
            throw new IllegalArgumentException("Невозможно пропарсить параметры, обнаружен null");
        }
    }

    private static List<String> openReadFile(Path inputDir) throws IOException {
        List<String> fileContainer;
        try {
            fileContainer = Files.readAllLines(inputDir);
            return fileContainer;
        } catch (IOException ioException) {
            throw new IOException("Невозможно сосчитать данные с файла");
        } catch (SecurityException securityException) {
            throw new IOException("Невозможно сосчитать данные с файла (нет прав)");
        }
    }

}
