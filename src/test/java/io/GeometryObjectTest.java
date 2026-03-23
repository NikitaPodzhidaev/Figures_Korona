package ru.shift.io;

import org.junit.jupiter.api.Test;
import ru.shift.geometry.GeometryParams;

import static org.junit.jupiter.api.Assertions.*;

class GeometryObjectTest {

    @Test
    void test_doubleArrayEqualsAddresses(){
        GeometryParams geometryParams1 = new GeometryParams(new double[] {1});
        GeometryParams geometryParams2 = new GeometryParams(new double[] {1});
        GeometryObject go1 = new GeometryObject("CIRCLE", geometryParams1);
        GeometryObject go2 = new GeometryObject("CIRCLE", geometryParams2);
        assertNotEquals(go1, go2);
    }
}