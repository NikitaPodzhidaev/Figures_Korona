package ru.shift.io;

// DTO-класс для хранения аргументов с командной строки
public record ParsedArgs(OutputTypes outputTypes, String inputDir, String outputDir) {}
