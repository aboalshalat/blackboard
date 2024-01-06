package de.fh_muenster.blackboard.scripting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Praktikum_III_Test extends Praktikum_II_Test {
    @Test
    @Timeout(1)
    public void testDerivativeOfFractionalFunction() throws Exception {
        x1 = 5;
        task = define("f(x) = 5/(3*x) ; y = f'(%.8f)", x1);
        returned = resultOf(task, 7);
        expected = (-5) / (3 * (Math.pow(x1, 2)));
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testFirstPowerFunction() throws Exception {
        expected = 5 * Math.pow(x1, 4);
        System.out.println("expected: " + expected);
        task = define("f(x) = x^5 ; y = f'(%.8f)" +
                "", x1);
        returned = resultOf(task, 7);
        //   System.out.println(returned);
        // Überprüfen Sie, ob das Ergebnis der berechneten Ableitung dem erwarteten Ergebnis entspricht
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testOtherVariable() throws Exception {
        expected = 5 * Math.pow(x1, 4);
        System.out.println("expected: " + expected);
        task = define("g(y) = y^5 ; z = g'(%.8f)" +
                "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }


    @Test
    @Timeout(1)
    public void testSinPowerSin() throws Exception {
        expected = Math.pow(Math.sin(x1), Math.sin(x1)) * (1 + Math.log(Math.sin(x1))) * Math.cos(x1);
        System.out.println("expected: " + expected);
        task = define("f(x) = sin(x)^sin(x) ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testLn() throws Exception {
        expected = Math.log(5) * Math.pow(5, x1);
        System.out.println("expected: " + expected);
        task = define("f(x) = 5^x ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testChainRule() throws Exception {
        expected = 7 * Math.cos(7 * x1 + 5);
        System.out.println("expected: " + expected);
        task = define("f(x) = sin(7*x+5) ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testOtherParameter() throws Exception {
        expected = 0;
        System.out.println("expected: " + expected);
        task = define("f(x) = h ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testSinPowerComplexerSin() throws Exception {
        expected = Math.pow(Math.sin(x1), Math.sin(x1)) * Math.cos(x1) * (Math.log(Math.sin(x1)) + 1);
        System.out.println("expected: " + expected);
        task = define("f(x) = sin(x)^sin(x) ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testComplexer() throws Exception {
        double x = x1;
        // h(u) = a sin(u) + cos(b u2)
        //h’(u)=af’(u)−2busin(bu2)
        expected = 3 * Math.cos(x) - 2 * 5 * x * Math.sin(5 * Math.pow(x, 2));
        System.out.println("expected: " + expected);
        task = define("f(x) = sin(x); a=3; b=5; h(u)=a*f(u)+cos(b*u^2);z = h'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testComplexerAssign() throws Exception {
        expected = 3 * 3 * Math.pow(x1, 2);
        System.out.println("expected: " + expected);
        task = define("f(x) = x^3; a=3; g(x)=a*f(x); z = g'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testComplexerCos() throws Exception {
        //h’(u)=af’(u)−2busin(bu2)
        expected = (-1) * 2 * 3 * x1 * Math.sin(3 * Math.pow(x1, 2));
        System.out.println("expected: " + expected);
        task = define("b= 3; h(u)=cos(b*u^2); z = h'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testTan() throws Exception {
        // h’(u)=af’(u)−2b*usin(bu2)
        expected = (-1) * 2 * 3 * x1 * Math.sin(3 * Math.pow(x1, 2));
        System.out.println("expected: " + expected);
        task = define("b= 3; h(u)=cos(b*u^2); z = h'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testAsin() throws Exception {
        //h’(u)=af’(u)−2busin(bu2)
        expected = 1 / (Math.sqrt(1 - Math.pow(x1, 2)));
        System.out.println("expected: " + expected);
        task = define("f(x)=asin(x) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testAsinInSin() throws Exception {
        expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=sin(asin(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testSinInAsin() throws Exception {
        expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=asin(sin(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testLne() throws Exception {
        expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=ln(exp(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void testExp() throws Exception {
        expected = Math.exp(x1);
        System.out.println("expected: " + expected);
        task = define("f(x)=exp(x) y=f'(%.8f)", x1);
        //returned = resultOf(task, 7);
        returned = blackboard.answer(Double.class, task);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testMultiDive() throws Exception {
        expected = 6 * x1;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^3 y=f''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testMultiDerivative() throws Exception {
        expected = 6 * x1;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^3 y=f''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testCosInAcos() throws Exception {
        expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=cos(acos(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testTanInAtan() throws Exception {
        expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=tan(atan(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testExpInLn() throws Exception {
        expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=ln(exp(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testSecondPower() throws Exception {
        expected = 3 * 2 * x1;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^3 y=f''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    // illegal tests
    @Test
    @Timeout(1)
    public void testIllegalTwoParamsInFunction() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected = 1;
            System.out.println("expected: " + expected);
            task = define("f(x,y)=y+x^3 y=f'(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }

    @Test
    @Timeout(1)
    public void testZeroDivideZero() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected = 1;
            System.out.println("expected: " + expected);
            task = define("f(x)=0/0 y=f'(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }

    @Test
    @Timeout(1)
    public void testIllegalFunctionName() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected = 1;
            System.out.println("expected: " + expected);
            task = define("f(x)=y+x^3 y='f(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }

    @Test
    @Timeout(1)
    public void testNotDefinedFunction() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected = 1;
            System.out.println("expected: " + expected);
            task = define("y='f(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }

    @Test
    @Timeout(1)
    public void testIllegalFunctionDefinition() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            System.out.println("expected: " + expected);
            task = define("f(x)=3*x + g(x)=7; z=y'(f(x1))", x1);
            returned = resultOf(task, 7);
        });
    }

    @Test
    @Timeout(1)
    public void testIllegalFunctionDivCall() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected = 2 * 3 * x1 * Math.cos(Math.pow(3 * x1, 2));
            System.out.println("expected: " + expected);
            task = define("f(x)=x^4 y='f(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }

    @Test
    @Timeout(1)
    public void testIllegalDivideByZero() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            double expected = 0;
            System.out.println("expected: " + expected);
            task = define("f(x)=x/0; z=f'(x)", x1);
            returned = resultOf(task, 7);
            System.out.println(returned);
            assertEquals(expected, returned, delta);
        });
    }

    @Test
    @Timeout(1)
    public void testDoubleDerivative() throws Exception {
        expected = 12 * Math.pow(x1, 2);
        System.out.println("expected: " + expected);
        task = define("f(x)=x^4; f'(3); y= f''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testMultipleDiv() throws Exception {
        expected = 0;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^3; y= f''''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testDivideFunction() throws Exception {
        expected = 1 / 2d;
        System.out.println("expected: " + expected);
        task = define("f(x)=x/2; y= f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testSin() throws Exception {
        expected = Math.sin(x1);
        System.out.println("expected: " + expected);
        task = define("f(x)=sin(x); y= f''''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testFunction() throws Exception {
        expected = 2 * x1;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^(2)/2;g(x)=x^(2)/2; y= f'(%.8f)+ g'(%.8f)", x1, x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testChainRuleSecound() throws Exception {
        double a = 3.0;
        double b = 2.0;

        double expected = a * Math.cos(x1) - 2 * b * x1 * Math.sin(b * x1 * x1);
        System.out.println("expected: " + expected);
        task = define("h(u) = %.8f * sin(u) + cos(%.8f * u^2); z = h'(%.8f)" + "", a, b, x1);
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testPowerZero() throws Exception {
        double expected = 0;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^0; z=f'(1);");
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testPowerOne() throws Exception {
        double expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^1; z=f'(1);");
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testPowerWithOtherLabel() throws Exception {
        double expected = 3;
        System.out.println("expected: " + expected);
        task = define("s=3;f(x)=x^s; z=f'(1);");
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testWithFunctionCall() throws Exception {
        double expected = 1;
        System.out.println("expected: " + expected);
        task = define("f(x)=x^cos(0); z=f'(1);");
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    // combine functionTests
    @Test
    @Timeout(1)
    public void testOneFunctionDivEqualsZero() throws Exception {
        double expected = 0;
        System.out.println("expected: " + expected);
        task = define("g(x)=7; f(x)=3*x; z=g'(%.8f)*f'(%.8f);", x1, x1);
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testAddZeroFunction() throws Exception {
        double expected = 3;
        System.out.println("expected: " + expected);
        task = define("g(x)=7; f(x)=3*x; z=g'(%.8f)+f'(%.8f);", x1, x1);
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testZeroFuncInOtherFunc() throws Exception {
        double expected = 0;
        System.out.println("expected: " + expected);
        task = define("g(x)=x/x; f(x)=3*x; z=g'(f'(%.8f));", x1);
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testSinCosDive() throws Exception {
        double expected = Math.pow(Math.sin(x1), Math.cos(x1)) * (Math.cos(x1) * (Math.cos(x1) / Math.sin(x1)) - Math.sin(x1) * Math.log(Math.sin(x1)));
        System.out.println("expected: " + expected);
        task = define("f(x)=sin(x)^cos(x); z=f'(%.8f);", x1);
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testMultiAssign() throws Exception {
        double expected = 7;
        System.out.println("expected: " + expected);
        task = define("a = 3; f(a) = 3*a; y = f(2); a+ 4", x1);
        returned = resultOf(task, 7);
        System.out.println(returned);
        assertEquals(expected, returned, delta);
    }

}