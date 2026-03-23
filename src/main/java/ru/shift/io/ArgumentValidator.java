package ru.shift.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public class ArgumentValidator {
    private ArgumentValidator(){}

    // OutputTypes outputTypes, two files from String to Path
    public static ValidatedArgs validateArgs(ParsedArgs parsedArgs) {
        Objects.requireNonNull(parsedArgs, "Невалидированные объекты равны null");
        return new ValidatorRegistry().validate(parsedArgs);
    }

    private static Path validateInputPath(String pathway){
        Path path = validatePathCreatable(pathway);
        if (Files.notExists(path)){
            throw new IllegalArgumentException("Не существует входного файла с таким названием");
        }
        validateFileReadable(path);
        return path;
    }


    // вынес в отдельный метод, т.к. строк в нем больше, чем в основном методе валидации
    private static void validateFileReadable(Path path){
        try {
            if(!Files.isReadable(path)){
                throw new IllegalArgumentException("Невозможно прочитать данный файл (нет прав)");
            }
        } catch (SecurityException se){
            throw new IllegalArgumentException("Нет прав для чтения данного файла");
        }
    }

    // проверка, возможно ли создать объект Path из данного пути-строки
    private static Path validatePathCreatable(String pathway){
        try {
            return Path.of(pathway).toAbsolutePath();
        } catch (InvalidPathException ipe){
            throw new IllegalArgumentException("Неверный путь файла");
        }
    }

    // проверка, указан ли конкретный файл, а не директория
    private static void validatePathToFile(Path path){
        if(Files.exists(path) && Files.isDirectory(path)){
            throw new IllegalArgumentException("Вместо файла для вывода указана директория");
        }
    }

    private static void creatableParentPath(Path parentPath){
        try {
            if(!Files.isWritable(parentPath)) {
                throw new IllegalArgumentException("Невозможно записать в данный каталог(нет прав)");
            }
        } catch (SecurityException se){
            throw new IllegalArgumentException("Нет прав для записи в данный каталог");
        }
    }

    private static void validateParentPath(Path path){

        Path parentPath = path.getParent();
        if(parentPath == null) parentPath = Path.of(".");

        // создадим родительскую директорию для файла, если ее нет
        try{
            if(Files.notExists(parentPath)) {
                Files.createDirectories(parentPath);
            }
        } catch (IOException exception){
            throw new IllegalArgumentException("Не удалось создать директорию для вывода");
        }
        creatableParentPath(parentPath);
    }

    /*
    ниже приведены стратегии по валидации значений.
    класс создан внутренним в ArgumentValidator, т.к. использует приватные методы для валидации с этого класса
     */
    private static final class ConsoleArgsValidator implements ValidateStrategy{

        @Override
        public ValidatedArgs validate(ParsedArgs unvalOptions) {
            Path inputDir = validateInputPath(unvalOptions.inputDir());
            return ValidatedArgs.console(inputDir);
        }
    }

    private static final class FileArgsValidator implements ValidateStrategy{

        private static Path validateOutputPath(String pathway){
            if(pathway == null) return null;
            Path path = validatePathCreatable(pathway);
            validatePathToFile(path);
            validateParentPath(path);
            return path;
        }

        @Override
        public ValidatedArgs validate(ParsedArgs unvalOptions) {
            Path inputDir = validateInputPath(unvalOptions.inputDir());
            Path outputDir = validateOutputPath(unvalOptions.outputDir());
            return ValidatedArgs.file(inputDir, outputDir);
        }
    }

    private static final class ValidatorRegistry {
        private final Map<OutputTypes, ValidateStrategy> VALIDATORS_MAP;

        ValidatorRegistry() {
            EnumMap<OutputTypes, ValidateStrategy> strategyEnumMap = new EnumMap<>(OutputTypes.class);
            strategyEnumMap.put(OutputTypes.CONSOLE, new ConsoleArgsValidator());
            strategyEnumMap.put(OutputTypes.FILE, new FileArgsValidator());
            this.VALIDATORS_MAP = strategyEnumMap;
        }

        ValidatedArgs validate(ParsedArgs unvalOptions){
            OutputTypes type = unvalOptions.outputTypes();
            ValidateStrategy strategy = VALIDATORS_MAP.get(type);
            return strategy.validate(unvalOptions);
        }
    }
}
