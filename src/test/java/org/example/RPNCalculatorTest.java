package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RPNCalculatorTest {
    private final RPNCalculator calc = new RPNCalculator();

    @Test void testAdd() { assertEquals(5, calc.eval("2+3")); }
    @Test void testSub() { assertEquals(3, calc.eval("5-2")); }
    @Test void testMul() { assertEquals(12, calc.eval("3*4")); }
    @Test void testDiv() { assertEquals(5, calc.eval("10/2")); }
    @Test void testPow() { assertEquals(8, calc.eval("2^3")); }
    @Test void testPrecedence() { assertEquals(14, calc.eval("2+3*4")); }
    @Test void testParentheses() { assertEquals(20, calc.eval("(2+3)*4")); }
    @Test void testComplex() { assertEquals(7.5, calc.eval("(2+3)*(4-1)/2")); }
}