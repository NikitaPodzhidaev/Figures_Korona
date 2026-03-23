package ru.shift.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.shift.geometry.GeometryFactory;
import ru.shift.geometry.GeometryFigure;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class WriterRegistryTest {

    @TempDir
    Path tmp;

    private GeometryFigure makeCircleFigure() throws IOException {
        Path in = tmp.resolve("circle.txt");
        GeometryFactory geometryFactory = new GeometryFactory();
        Files.writeString(in, "CIRCLE" + System.lineSeparator() + "10", StandardCharsets.UTF_8);
        var obj = InputFileReader.readFileInfo(in);
        return geometryFactory.create(obj);
    }

    @Test
    void write_console_prints_figure_to_stdout() throws IOException {
        GeometryFigure figure = makeCircleFigure();
        WriterRegistry registry = new WriterRegistry();

        PrintStream orig = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos, true, StandardCharsets.UTF_8);
        System.setOut(ps);
        try {
            ValidatedArgs vo = new ValidatedArgs(OutputTypes.CONSOLE, tmp.resolve("in.txt"), null);
            registry.write(vo, figure);
            ps.flush();
        } finally {
            System.setOut(orig);
        }

        String console = baos.toString(StandardCharsets.UTF_8);
        assertTrue(console.contains(figure.strFigureInfo()),
                "Ожидали увидеть в консоли описание фигуры");
    }

    @Test
    void write_file_writes_figure_to_output_file() throws IOException {
        GeometryFigure figure = makeCircleFigure();
        WriterRegistry registry = new WriterRegistry();

        Path out = tmp.resolve("out.txt");
        ValidatedArgs vo = new ValidatedArgs(OutputTypes.FILE, /*input*/ tmp.resolve("in.txt"), /*output*/ out);

        registry.write(vo, figure);

        String content = Files.readString(out, StandardCharsets.UTF_8);
        assertTrue(content.contains(figure.strFigureInfo()),
                "Ожидали увидеть в файле описание фигуры");
    }

}
