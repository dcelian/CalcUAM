package calculator;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculatorTest {

    private static Calculator calculator;

    @BeforeClass
    public static void init() {
        calculator = new Calculator();
    }

    @Test
    public void testPowerTwoNumbers() {
        Assert.assertEquals(8.0, calculator.powerTwoNumbers(2, 3), 0.001);
    }

    @Test
    public void testSqrt() {
        Assert.assertEquals(3.0, calculator.sqrt(9), 0.001);
    }

    @Test
    public void testCalculateSquareArea() {
        Assert.assertEquals(16.0, calculator.CalculateSquareArea(4), 0.001);
    }

    @Test
    public void testCalculateRectArea() {
        Assert.assertEquals(12.0, calculator.CalculateRectArea(3, 4), 0.001);
    }

    @Test
    public void testCalculateSquareCirc() {
        Assert.assertEquals(16, calculator.CalculateSquareCirc(4));
    }

    @Test
    public void testCalculateRectCirc() {
        Assert.assertEquals(14, calculator.CalculateRectCirc(3, 4));
    }

    @Test
    public void testCalculateTriangleArea() {
        Assert.assertEquals(10.0, calculator.CalculateTriangleArea(5, 4), 0.001);
    }

    @Test
    public void testCalculateTriangleCirc() {
        Assert.assertEquals(12.0, calculator.CalculateTriangleCirc(3, 4, 5), 0.001);
    }

    @Test
    public void testConvertCelsiusToFarenheit() {
        Assert.assertEquals(68.0, calculator.convertCelsiusToFarenheit(20), 0.001);
    }

    @Test
    public void testConvertFarenheitToCelsius() {
        Assert.assertEquals(20.0, calculator.convertFarenheitToCelsius(68), 0.001);
    }

    @Test
    public void testConvertFromMphToKph() {
        Assert.assertEquals(16.1, calculator.convertFromMphToKph(10), 0.001);
    }

    @Test
public void testFactorial() {
    Assert.assertEquals(1, calculator.factorial(0));
    Assert.assertEquals(1, calculator.factorial(1));
    Assert.assertEquals(120, calculator.factorial(5));
}

    @Test
    public void testFibbonacci() {
        Assert.assertEquals(0, calculator.fibbonacci(0));
        Assert.assertEquals(1, calculator.fibbonacci(1));
        Assert.assertEquals(1, calculator.fibbonacci(2));
        Assert.assertEquals(5, calculator.fibbonacci(5));
    }

    @Test
    public void testFindGCD() {
        Assert.assertEquals(10, calculator.findGCD(10, 0));
        Assert.assertEquals(5, calculator.findGCD(10, 5));
    }

    @Test
    public void testFindLCM() {
        Assert.assertEquals(10, calculator.findLCM(10, 5));
    }

    @Test
    public void testIsPrime() {
        Assert.assertFalse(calculator.isPrime(1));
        Assert.assertFalse(calculator.isPrime(-5));
        
        Assert.assertTrue(calculator.isPrime(7));
        Assert.assertTrue(calculator.isPrime(2));
        
        Assert.assertFalse(calculator.isPrime(4));
    }
}