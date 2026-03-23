package ru.shift.geometry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TriangleTest {
    private final Triangle testTriangle = new Triangle(new GeometryParams(new double[] {5,6,7}));

    @Test
    void test_nameEqualsTriangle(){
        String expectedName = "Треугольник";
        assertEquals(expectedName, testTriangle.getFigureType());
    }

    @Test
    void testCalculateAllSizes(){
        // информация про углы с онлайн-калькуляторов
        double expectedPerimeter = 5 + 6 + 7;
        double expectedArea = 14.696938;
        double expectedAlphaSize = 57.122;
        double expectedDeltaSize = 78.463;
        double expectedGammaSize = 44.415;

        assertEquals(expectedArea, testTriangle.getArea(), 1e-2);
        assertEquals(expectedPerimeter, testTriangle.getPerimeter(), 1e-2);
        assertEquals(expectedAlphaSize, testTriangle.getAlphaSize(), 1e-2);
        assertEquals(expectedDeltaSize, testTriangle.getDeltaSize(), 1e-2);
        assertEquals(expectedGammaSize, testTriangle.getGammaSize(), 1e-2);
    }

}