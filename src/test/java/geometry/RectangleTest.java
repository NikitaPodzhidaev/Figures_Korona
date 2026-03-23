package ru.shift.geometry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RectangleTest {
    private final Rectangle rectangle = new Rectangle(new GeometryParams(new double[] {2,5}));

    @Test
    void test_equalsRectangleName(){
        String expected = "Прямоугольник";
        assertEquals(expected, rectangle.getFigureType());
    }

    @Test
    void test_lengthWidth(){
        double expectedLength = 5;
        double expectedWidth = 2;
        assertEquals(expectedLength, rectangle.getLength());
        assertEquals(expectedWidth, rectangle.getWidth());
    }

    @Test
    void test_calculateRectangleParameters(){
        double expectedArea = 2 * 5;
        double expectedPerimeter = (2*2 + 5*2);
        double expectedDiagonal = Math.sqrt(2*2 + 5*5);

        assertEquals(expectedDiagonal, rectangle.getDiagonal(), 1e-2);
        assertEquals(expectedArea, rectangle.getArea(), 1e-2);
        assertEquals(expectedPerimeter, rectangle.getPerimeter(), 1e-2);
    }
}