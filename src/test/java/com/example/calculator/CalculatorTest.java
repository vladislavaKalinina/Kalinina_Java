package com.example.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Сложение: 26 + 5 = 31")
    void testAdd() {
        assertEquals(31.0, calculator.add(26, 5), 1e-9);
    }

    @Test
    @DisplayName("Вычитание: 26 - 5 = 21")
    void testSubtract() {
        assertEquals(21.0, calculator.subtract(26, 5), 1e-9);
    }

    @Test
    @DisplayName("Умножение: 26 * 5 = 130")
    void testMultiply() {
        assertEquals(130.0, calculator.multiply(26, 5), 1e-9);
    }

    @Test
    @DisplayName("Деление: 26 / 5 = 5.2")
    void testDivide() {
        assertEquals(5.2, calculator.divide(26, 5), 1e-9);
    }

    @Test
    @DisplayName("Деление на ноль вызывает ошибку")
    void testDivideByZero() {
        ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(26, 0)
        );
        assertEquals("Деление на ноль невозможно", ex.getMessage());
    }

    @Test
    @DisplayName("Вычитание числа из самого себя даёт ноль: 26 - 26 = 0")
    void testSubtractSelf() {
        assertEquals(0.0, calculator.subtract(26, 26), 1e-9);
    }

    @Test
    @DisplayName("Вычитание из меньшего большего даёт минус: 5 - 26 = -21")
    void testSubtractNegativeResult() {
        assertEquals(-21.0, calculator.subtract(5, 26), 1e-9);
    }

    @Test
    @DisplayName("Деление числа на самого себя даёт единицу: 26 / 26 = 1")
    void testDivideByItself() {
        assertEquals(1.0, calculator.divide(26, 26), 1e-9);
    }
}
