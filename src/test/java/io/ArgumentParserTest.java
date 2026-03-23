package ru.shift.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ArgumentParserTest {

    @TempDir
    static Path temp;

    static Path makeTestFile(String name) throws IOException{
        Path somePath = temp.resolve(name);
        Files.writeString(somePath, "test");
        return somePath.toAbsolutePath();
    }

    @Test
    void parseArgs_console_ok() throws IOException {
        Path in = makeTestFile("in.txt");
        ParsedArgs parsedArgs = ArgumentParser.parseArgs(new String[] {"-in", in.toString(), "-co"});
        ValidatedArgs validatedArgs = ArgumentValidator.validateArgs(parsedArgs);
        assertEquals(in, validatedArgs.inputDir());
        assertEquals(OutputTypes.CONSOLE, parsedArgs.outputTypes());
        assertNull(parsedArgs.outputDir());
    }

    @Test
    void parseArgs_file_ok() throws IOException {
        Path in = makeTestFile("in.txt");
        Path output = makeTestFile("output.txt");
        ParsedArgs parsedArgs = ArgumentParser.parseArgs(new String[] {"-od", output.toString(), "-in", in.toString()});
        ValidatedArgs validatedArgs = ArgumentValidator.validateArgs(parsedArgs);
        assertEquals(OutputTypes.FILE, validatedArgs.outputTypes());
        assertEquals(output, validatedArgs.outputDir());
    }

    @Test
    void parseArgs_unknownFlags() throws IOException {
        Path in = makeTestFile("in.txt");
        String[] strings = new String[]{"-in", in.toString(), "abracadabra"};
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                ArgumentParser.parseArgs(strings)
        );
        assertFalse(ex.getMessage().startsWith("Такого флага не существует"));
    }


}