package org.psixxo.calc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BaseCalcTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {

        calculator = new BaseCalc();
    }

    @Test
    void testAddition() {

        assertEquals(10.0, calculator.addition(8.0, 2.0));
    }

    @Test
    void testSubtraction() {

        assertEquals(6.0, calculator.subtraction(8.0, 2.0));
    }

    @Test
    void testMultiplication() {

        assertEquals(16.0, calculator.multiplication(8.0, 2.0));
    }

    @Test
    void testDivision() {

        assertEquals(4.0, calculator.division(8.0, 2.0));
        assertEquals(0.0, calculator.division(6.0, 0.0));
    }
}
