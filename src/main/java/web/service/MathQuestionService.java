package web.service;

public class MathQuestionService {

    /**
     * Calculate Q1 result (addition). Returns NaN for invalid input.
     */
    public static double q1Addition(String number1, String number2) {
        if (isInvalid(number1) || isInvalid(number2)) {
            return Double.NaN;
        }
        try {
            return Double.valueOf(number1) + Double.valueOf(number2);
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    /**
     * Calculate Q2 result (subtraction). Returns NaN for invalid input.
     */
    public static double q2Subtraction(String number1, String number2) {
        if (isInvalid(number1) || isInvalid(number2)) {
            return Double.NaN;
        }
        try {
            return Double.valueOf(number1) - Double.valueOf(number2);
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    /**
     * Calculate Q3 result (multiplication). Returns NaN for invalid input.
     */
    public static double q3Multiplication(String number1, String number2) {
        if (isInvalid(number1) || isInvalid(number2)) {
            return Double.NaN;
        }
        try {
            return Double.valueOf(number1) * Double.valueOf(number2);
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    private static boolean isInvalid(String s) {
        return s == null || s.trim().isEmpty();
    }
}