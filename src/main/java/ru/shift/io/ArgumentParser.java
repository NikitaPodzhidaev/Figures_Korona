package ru.shift.io;

import java.io.IOException;
import java.util.Arrays;
import java.util.ListIterator;

public class ArgumentParser {

    private ArgumentParser() {
    }
    /*
    Парсер аргументов командной строки на соответствием нужным:
    -in [файл]   - для входного файла
    -co          - для записи в консоль
    -od [файл]   - для выходного файла.
    Пример 1: -in task2/input.txt -od task2/output.txt      <-- запись в файл output.txt файла input.txt
    Пример 2: -in task2/input.txt -co       <-- запись в консоль файла input.txt
     */

    public static ParsedArgs parseArgs(String[] args) throws IOException {
        if(args.length == 0) throw new IOException("Пустая строка аргументов");
        OutputTypes outputTypes = OutputTypes.CONSOLE;
        String outputDir = null;
        String inputDir = null;
        ListIterator<String> argumentIterator = Arrays.asList(args).listIterator();

        while (argumentIterator.hasNext()) {

            String stringArgument = argumentIterator.next();
            if (!stringArgument.startsWith("-")) throw new IllegalArgumentException("Первым аргументом ожидался флаг");

            switch (executeNormalizedArg(stringArgument)) {
                case IN -> inputDir = nextArgumentValue(argumentIterator);
                case OD -> {
                    outputDir = nextArgumentValue(argumentIterator);
                    outputTypes = OutputTypes.FILE;
                }
                case CO -> outputTypes = OutputTypes.CONSOLE;
            }

        }

        return new ParsedArgs(outputTypes, inputDir, outputDir);
    }

    private static ConsoleArguments executeNormalizedArg(String stringArgument) {
        try {
            return ConsoleArguments.valueOf(stringArgument.substring(1).toUpperCase());
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Неизвестный флаг");
        }
    }


    /*
    хелпер-метод, чтобы в методе parseArgs switch-case выглядил лаконично,
    без затрудняющих чтение if-ов
     */
    private static String nextArgumentValue(ListIterator<String> it) {
        if (!it.hasNext()) {
            throw new IllegalArgumentException("После флага не указано значение");
        }
        return it.next();
    }

}
