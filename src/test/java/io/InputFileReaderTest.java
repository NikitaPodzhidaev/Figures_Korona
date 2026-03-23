package ru.shift.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class InputFileReaderTest {

    @TempDir
    Path tempDir;

    private Path writeTempFile(String name, String... lines) throws IOException {
        Path f = tempDir.resolve(name);
        Files.writeString(f, String.join(System.lineSeparator(), lines), StandardCharsets.UTF_8);
        return f;
    }

    @Test
    void readFileInfo_circle_ok() throws IOException {
        Path file = writeTempFile("in_circle.txt",
                "CIRCLE",
                "10.5"
        );

        GeometryObject obj = InputFileReader.readFileInfo(file);

        assertEquals("CIRCLE", obj.geometryString());
        assertArrayEquals(new double[]{10.5}, obj.geometryParams().numbersParams(), 1e-9);
    }

    @Test
    void readFileInfo_triangle_ok_spaces() throws IOException {
        Path file = writeTempFile("in_triangle.txt",
                "TRIANGLE",
                "3    4     5"
        );

        GeometryObject obj = InputFileReader.readFileInfo(file);

        assertEquals("TRIANGLE", obj.geometryString());
        assertArrayEquals(new double[]{3.0, 4.0, 5.0}, obj.geometryParams().numbersParams(), 1e-9);
    }

    @Test
    void readFileInfo_wrong_lines_count_one_line() throws IOException {
        Path file = writeTempFile("in_bad1.txt",
                "CIRCLE"
        );

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputFileReader.readFileInfo(file));

        assertEquals("В файле не содержатся не две необходимые строки со значениями", ex.getMessage());
    }

    @Test
    void readFileInfo_wrong_lines_count_three_lines() throws IOException {
        Path file = writeTempFile("in_bad2.txt",
                "RECTANGLE",
                "2 5",
                "лишняя строка"
        );

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputFileReader.readFileInfo(file));

        assertEquals("В файле не содержатся не две необходимые строки со значениями", ex.getMessage());
    }

    @Test
    void readFileInfo_params_not_numbers() throws IOException {
        Path file = writeTempFile("in_bad_params.txt",
                "CIRCLE",
                "abc 1.0"
        );

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputFileReader.readFileInfo(file));

        assertEquals("Невозможно пропарсить строку параметров в числа", ex.getMessage());
    }

    @Test
    void readFileInfo_params_empty_line() throws IOException {
        Path file = writeTempFile("in_empty_params.txt",
                "TRIANGLE",
                ""
        );

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> InputFileReader.readFileInfo(file));

        assertEquals("В файле не содержатся не две необходимые строки со значениями", ex.getMessage());
    }

    @Test
    void readFileInfo_file_not_exist() {
        Path file = tempDir.resolve("no_such_file.txt");

        IOException ex = assertThrows(IOException.class,
                () -> InputFileReader.readFileInfo(file));

        assertEquals("Невозможно сосчитать данные с файла", ex.getMessage());
    }
}
