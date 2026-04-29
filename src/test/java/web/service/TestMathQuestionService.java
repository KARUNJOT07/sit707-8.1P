package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

    // ---------- Q1: Addition ----------
    @Test
    public void testAddPositive() {
        Assert.assertEquals(5.0, MathQuestionService.q1Addition("2", "3"), 0);
    }

    @Test
    public void testAddNegative() {
        Assert.assertEquals(-5.0, MathQuestionService.q1Addition("-2", "-3"), 0);
    }

    @Test
    public void testAddDecimal() {
        Assert.assertEquals(3.5, MathQuestionService.q1Addition("1.2", "2.3"), 0.0001);
    }

    @Test
    public void testAddZero() {
        Assert.assertEquals(7.0, MathQuestionService.q1Addition("7", "0"), 0);
    }

    @Test
    public void testAddEmptyFirst() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("", "3")));
    }

    @Test
    public void testAddEmptyBoth() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("", "")));
    }

    @Test
    public void testAddNullInput() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition(null, "3")));
    }

    @Test
    public void testAddNonNumeric() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("abc", "3")));
    }

    // ---------- Q2: Subtraction ----------
    @Test
    public void testSubtractPositive() {
        Assert.assertEquals(5.0, MathQuestionService.q2Subtraction("8", "3"), 0);
    }

    @Test
    public void testSubtractNegativeResult() {
        Assert.assertEquals(-5.0, MathQuestionService.q2Subtraction("3", "8"), 0);
    }

    @Test
    public void testSubtractEmpty() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction("", "3")));
    }

    @Test
    public void testSubtractNonNumeric() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction("xyz", "3")));
    }

    // ---------- Q3: Multiplication ----------
    @Test
    public void testMultiplyPositive() {
        Assert.assertEquals(12.0, MathQuestionService.q3Multiplication("3", "4"), 0);
    }

    @Test
    public void testMultiplyByZero() {
        Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("9", "0"), 0);
    }

    @Test
    public void testMultiplyNegatives() {
        Assert.assertEquals(6.0, MathQuestionService.q3Multiplication("-2", "-3"), 0);
    }

    @Test
    public void testMultiplyDecimal() {
        Assert.assertEquals(2.5, MathQuestionService.q3Multiplication("1.25", "2"), 0.0001);
    }

    @Test
    public void testMultiplyEmpty() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication("", "4")));
    }

    @Test
    public void testMultiplyNull() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication(null, null)));
    }

    @Test
    public void testMultiplyNonNumeric() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication("foo", "bar")));
    }
}