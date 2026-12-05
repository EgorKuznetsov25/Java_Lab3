package ru.kuznetsov.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class PowerCalculator {
    public static double calculate(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }
}
