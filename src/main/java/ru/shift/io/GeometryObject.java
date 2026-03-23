package ru.shift.io;

import ru.shift.geometry.GeometryEnum;
import ru.shift.geometry.GeometryParams;

import java.util.Objects;

// DTO-класс для хранения данных в паре: [Вид геометрической фигуры; параметры с файла]
public record GeometryObject(String geometryString, GeometryParams geometryParams) {
    /*
    при создании геометрического объекта проводится минимальная валидация:
    на null,
    на существование соответствующей геометрической фигуры в Enum.
     */
    public GeometryObject {
        Objects.requireNonNull(geometryString, "Вид геометрической фигуры указан null");
        Objects.requireNonNull(geometryParams, "Параметры с файла указаны null");
        try {
            GeometryEnum.valueOf(geometryString);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Указанной геометрической фигуры не существует");
        }
    }

}
