package ru.shift.geometry;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GeometryFigureTest {

    static class TestFigure extends GeometryFigure {
        private final double[] params;

        TestFigure(GeometryParams geometryParams) {
            super(geometryParams);
            this.params = geometryParams.numbersParams();
            this.figureType = "TEST";
            calculateArea();
            calculatePerimeter();
        }

        @Override
        protected void calculateArea() {
            // area = первый параметр
            this.area = params[0];
        }

        @Override
        protected void calculatePerimeter() {
            // perimeter = второй параметр (если есть), иначе 0
            this.perimeter = params.length > 1 ? params[1] : 0.0;
        }

        @Override
        public <T> T accept(FigureVisitor<T> v) {
            return null;
        }

    }

    @Test
    void ctor_zero_params_throws() {
        var ex = assertThrows(IllegalArgumentException.class, () -> new TestFigure(new GeometryParams(new double[]{})));
        assertEquals("Для фигуры указаны 0 параметров", ex.getMessage());
    }

    @Test
    void round_truncates_two_decimals() {
        GeometryFigure f = new TestFigure(new GeometryParams(new double[] {1.00})); // значения не важны

        assertEquals(1.23, f.round(1.239), 1e-2);
        assertEquals(1.20, f.round(1.20), 1e-2);
        assertEquals(-1.24, f.round(-1.231), 1e-2);
    }

    @Test
    void getters_return_raw_values() {
        GeometryFigure f = new TestFigure(new GeometryParams(new double[] {12.345, 7.891}));
        assertEquals(12.345, f.getArea(), 1e-2);
        assertEquals(7.891, f.getPerimeter(), 1e-2);
    }
}
