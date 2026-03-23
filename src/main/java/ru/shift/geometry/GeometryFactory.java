package ru.shift.geometry;

import ru.shift.io.GeometryObject;

import java.util.EnumMap;

public class GeometryFactory {

    private static final EnumMap<GeometryEnum, FigureCreator> FACTORIES_MAP = new EnumMap<>(GeometryEnum.class);


    public GeometryFactory() {
        FACTORIES_MAP.put(GeometryEnum.CIRCLE, Circle::of);
        FACTORIES_MAP.put(GeometryEnum.RECTANGLE, Rectangle::of);
        FACTORIES_MAP.put(GeometryEnum.TRIANGLE, Triangle::of);
    }

    public GeometryFigure create(GeometryObject geometryObject) {
        GeometryEnum type = GeometryEnum.valueOf(geometryObject.geometryString());
        FigureCreator figureCreator = FACTORIES_MAP.get(type);
        return figureCreator.create(geometryObject.geometryParams());
    }
}
