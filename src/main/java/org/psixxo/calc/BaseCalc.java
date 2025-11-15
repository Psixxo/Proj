package org.psixxo.calc;

public class BaseCalc implements Calculator {

    @Override
    public double addition (double a, double b) {

        return a + b;
    }

    @Override
    public double subtraction (double a, double b) {

        return a - b;
    }

    @Override
    public double multiplication (double a, double b) {

        return a * b;
    }

    @Override
    public double division (double a, double b) {

        if (a == 0 || b == 0) {

            return 0;
        }

        return a / b;
    }
}
