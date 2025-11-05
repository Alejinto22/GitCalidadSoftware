package edu.unac;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void add() {
        Calculator calculator = new Calculator();
        assertEquals(5,calculator.add(2,3));
    }
    @Test
    void testSubstractration() {
        Calculator calculator = new Calculator();
        assertEquals(2,calculator.subtract(5,3));
    }
    @Test
    void testDivision() {
        Calculator calculator = new Calculator();
        assertEquals(2,calculator.divide(6,3));
    }
}