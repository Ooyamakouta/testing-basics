package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add_shouldReturnSum() {
        assertEquals(5, calculator.add(4, 4));
        assertEquals(-1, calculator.add(-2, 4));
    }

    @Test
    void subtract_shouldReturnDifference() {
        assertEquals(1, calculator.subtract(6, 2));
        assertEquals(-3, calculator.subtract(-2, 1));
    }

    @Test
    void multiply_shouldReturnProduct() {
        assertEquals(6, calculator.multiply(2, 2));
        assertEquals(0, calculator.multiply(0, 5));
    }

    @Test
    void divide_shouldReturnQuotient() {
        assertEquals(2, calculator.divide(6, 3));
        assertEquals(-2, calculator.divide(-6, 3));
    }

    @Test
    void divide_byZero_shouldThrowException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void testPow() {
        double result = calculator.pow(2, 3);
        assertEquals(8.0, result, 0.0001);
    }
}
