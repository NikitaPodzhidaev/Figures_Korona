package ru.shift.geometry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CircleTest {
    private final Circle circleOne = new Circle(new GeometryParams(new double[]{1.0}));

    @Test
    void test_calculateDiameterAreaPerimeter_circleOne(){
        double expectedDiameter = 2.0;
        double expectedArea = Math.PI * 1.0 * 1.0;
        double expectedPerimeter = Math.PI * expectedDiameter;

        assertEquals(1.0, circleOne.getRadius(), 1e-2);
        assertEquals(expectedArea, circleOne.getArea(), 1e-2);
        assertEquals(expectedPerimeter, circleOne.getPerimeter(), 1e-2);
        assertEquals(expectedDiameter, circleOne.getDiameter(), 1e-2);
    }

    @Test
    void test_nameEqualsCircle(){
        String expectedFigureName = "Круг";
        assertEquals(expectedFigureName, circleOne.getFigureType());
    }

}