package ru.shift.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

import static org.junit.jupiter.api.Assertions.*;

class ArgumentValidatorTest {

    @TempDir
    Path tmp;

    private Path createInputFile(String name, String content) throws IOException {
        Path f = tmp.resolve(name);
        Files.writeString(f, content, StandardCharsets.UTF_8);
        return f;
    }

    private ParsedArgs unval(OutputTypes type, String in, String out) {
        return new ParsedArgs(type, in, out);
    }

    @Test
    void console_ok() throws IOException {
        Path in = createInputFile("in.txt", "data");
        ValidatedArgs vo = ArgumentValidator.validateArgs(
                unval(OutputTypes.CONSOLE, in.toString(), null)
        );

        assertEquals(OutputTypes.CONSOLE, vo.outputTypes());
        assertEquals(in.toAbsolutePath(), vo.inputDir());
        assertNull(vo.outputDir());
    }

    @Test
    void file_ok_creates_parent_dirs() throws IOException {
        Path in = createInputFile("in.txt", "data");
        Path out = tmp.resolve("nested/dir/out.txt");

        ValidatedArgs vo = ArgumentValidator.validateArgs(
                unval(OutputTypes.FILE, in.toString(), out.toString())
        );

        assertEquals(OutputTypes.FILE, vo.outputTypes());
        assertEquals(in.toAbsolutePath(), vo.inputDir());
        assertEquals(out.toAbsolutePath(), vo.outputDir());
        assertTrue(Files.exists(out.getParent()), "Ожидали, что родительская директория будет создана");
    }

    @Test
    void input_not_exists() {
        Path missing = tmp.resolve("nope.txt");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                ArgumentValidator.validateArgs(
                        unval(OutputTypes.CONSOLE, missing.toString(), null)
                )
        );
        assertEquals("Не существует входного файла с таким названием", ex.getMessage());
    }

    @Test
    void output_is_directory() throws IOException {
        Path in = createInputFile("in.txt", "data");
        Path outDir = Files.createDirectories(tmp.resolve("justDir"));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                ArgumentValidator.validateArgs(
                        unval(OutputTypes.FILE, in.toString(), outDir.toString())
                )
        );

        assertEquals("Вместо файла для вывода указана директория", ex.getMessage());
    }

    @Test
    void unvalidated_is_null() {
        NullPointerException ex = assertThrows(NullPointerException.class, () ->
                ArgumentValidator.validateArgs(null)
        );
        assertEquals("Невалидированные объекты равны null", ex.getMessage());
    }

    @Test
    void output_type_null_causes_npe() throws IOException {
        Path in = createInputFile("in.txt", "data");

        assertThrows(NullPointerException.class, () ->
                ArgumentValidator.validateArgs(
                        unval(null, in.toString(), tmp.resolve("x.txt").toString())
                )
        );
    }
}
