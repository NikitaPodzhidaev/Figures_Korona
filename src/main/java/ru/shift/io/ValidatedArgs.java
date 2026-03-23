package ru.shift.io;

import java.nio.file.Path;
import java.util.Objects;

public record ValidatedArgs(OutputTypes outputTypes, Path inputDir, Path outputDir) {

    // в этом конструкторе проверяем на null'ы сразу при создании объекта
    public ValidatedArgs {
        Objects.requireNonNull(outputTypes, "Тип вывода указан null");
        Objects.requireNonNull(inputDir, "Выходной файл указан null");
        if(outputTypes == OutputTypes.FILE && outputDir == null){
            throw new IllegalArgumentException("Не указан путь для выходного файла");
        }
        if(outputTypes == OutputTypes.CONSOLE && outputDir != null) {
            throw new IllegalArgumentException("Для вывода в консоль указание выходного файла не нужно");
        }
    }

    public static ValidatedArgs console(Path inputDir){
        return new ValidatedArgs(OutputTypes.CONSOLE, inputDir, null);
    }

    public static ValidatedArgs file(Path inputDir, Path outputDir) {
        return new ValidatedArgs(OutputTypes.FILE, inputDir, outputDir);
    }

}