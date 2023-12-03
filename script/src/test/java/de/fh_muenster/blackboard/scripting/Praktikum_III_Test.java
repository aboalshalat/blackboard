package de.fh_muenster.blackboard.scripting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Praktikum_III_Test extends Praktikum_II_Test{
    @Test
    @Timeout(1)
    public void testDerivativeOfFractionalFunction() throws Exception {
        x1 = 5;
        task = define("f(x) = 5/(3*x) ; y = f'(%.8f)", x1);
        returned = resultOf(task, 7);
        expected = (15) /(9*(Math.pow(x1, 2)));
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void testFirstPowerFunction() throws Exception {
        expected = 5 * Math.pow(x1, 4);
        System.out.println("expected: "+expected);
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
        System.out.println("expected: "+expected);
        task = define("g(y) = y^5 ; z = g'(%.8f)" +
                "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testOtherSymbol() throws Exception {
        expected = Math.cos(x1);
        System.out.println("expected: "+expected);
        task = define("f(x) = sin(x) ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void sinPowerSin() throws Exception {
        expected = Math.pow(Math.sin(x1), Math.sin(x1)) * (1 + Math.log(Math.sin(x1))) * Math.cos(x1);
        System.out.println("expected: "+expected);
        task = define("f(x) = sin(x)^sin(x) ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void testLn() throws Exception {
        expected =Math.log(5)*Math.pow(5,x1);
        System.out.println("expected: "+expected);
        task = define("f(x) = 5^x ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void testChainRule() throws Exception {
        expected = 7*Math.cos(7*x1+5);
        System.out.println("expected: "+expected);
        task = define("f(x) = sin(7*x+5) ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void testOtherParameter() throws Exception {
        expected = 0;
        System.out.println("expected: "+expected);
        task = define("f(x) = h ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }


    @Test
    @Timeout(1)
    public void sinPowerComplexerSin() throws Exception {
        expected =Math.pow(Math.sin(x1),Math.sin(x1)) * Math.cos(x1) * (Math.log(Math.sin(x1))+ 1);
        System.out.println("expected: "+expected);
        task = define("f(x) = sin(x)^sin(x) ; z = f'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void complexer() throws Exception {
        double x = x1;
        // h(u) = a sin(u) + cos(b u2)
        //h’(u)=af’(u)−2busin(bu2)
        expected =3*Math.cos(x)-2*5*x*Math.sin(5*Math.pow(x,2));
        System.out.println("expected: "+expected);
        task = define("f(x) = sin(x); a=3; b=5; h(u)=a*f(u)+cos(b*u^2);z = h'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void complexer2() throws Exception {
        expected = 3 * 3 * Math.pow(x1,2);
        System.out.println("expected: "+expected);
        task = define("f(x) = x^3; a=3; g(x)=a*f(x); z = g'(%.8f)" + "", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void complexer3() throws Exception {
        //h’(u)=af’(u)−2busin(bu2)
        expected =(-1)* 2* 3*x1 *Math.sin(3*Math.pow(x1,2));
        System.out.println("expected: "+expected);
        task = define("b= 3; h(u)=cos(b*u^2); z = h'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void tan() throws Exception {
        //h’(u)=af’(u)−2busin(bu2)
        expected =(-1)* 2* 3*x1 *Math.sin(3*Math.pow(x1,2));
        System.out.println("expected: "+expected);
        task = define("b= 3; h(u)=cos(b*u^2); z = h'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void asin() throws Exception {
        //h’(u)=af’(u)−2busin(bu2)
        expected =1/(Math.sqrt(1-Math.pow(x1,2)));
        System.out.println("expected: "+expected);
        task = define("f(x)=asin(x) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void asinSin() throws Exception {
        expected =1;
        System.out.println("expected: "+expected);
        task = define("f(x)=sin(asin(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void sinInAsin() throws Exception {
        expected =1;
        System.out.println("expected: "+expected);
        task = define("f(x)=asin(sin(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void lne() throws Exception {
        expected =1;
        System.out.println("expected: "+expected);
        task = define("f(x)=ln(exp(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void multiDive() throws Exception {
        expected =6*x1;
        System.out.println("expected: "+expected);
        task = define("f(x)=x^3 y=f''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void test() throws Exception {
        expected =6*x1;
        System.out.println("expected: "+expected);
        task = define("f(x)=x^3 y=f''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void cosInAcos() throws Exception {
        expected =1;
        System.out.println("expected: "+expected);
        task = define("f(x)=cos(acos(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void tanInAtan() throws Exception {
        expected =1;
        System.out.println("expected: "+expected);
        task = define("f(x)=tan(atan(x)) y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }
// not workingTests
    @Test
    @Timeout(1)
    public void secondPower() throws Exception {
        expected =3*2*x1;
        System.out.println("expected: "+expected);
        task = define("f(x)=x^3 y=f''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

// illegal tests
    @Test
    @Timeout(1)
    public void TwoParams() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        expected =1;
        System.out.println("expected: "+expected);
        task = define("f(x,y)=y+x^3 y=f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    });
}
    @Test
    @Timeout(1)
    public void functtionName() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected =1;
            System.out.println("expected: "+expected);
            task = define("f(x)=y+x^3 y='f(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }

    @Test
    @Timeout(1)
    public void chainRule() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected =2*3*x1*Math.cos(Math.pow(3*x1,2));
            System.out.println("expected: "+expected);
            task = define("f(x)=sin(3x^2) y='f(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }
    @Test
    @Timeout(1)
    public void allRules() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            expected =2*3*x1*Math.cos(Math.pow(3*x1,2)*Math.pow(x1,x1) + Math.sin(3*Math.pow(x1,2))*(Math.log(x1)+1)*Math.pow(x1,x1));
            System.out.println("expected: "+expected);
            task = define("f(x)=sin(3x^2)*x^x y='f(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
        });
    }


    @Test
    @Timeout(1)
    public void tesDoubleDerivate() throws Exception{
            expected =12*Math.pow(x1,2);
            System.out.println("expected: "+expected);
            task = define("f(x)=x^4; f'(3); y= f''(%.8f)", x1);
            returned = resultOf(task, 7);
            assertEquals(expected, returned, delta);
    }


    @Test
    @Timeout(1)
    public void testMultipleDiv() throws Exception{
        expected =0;
        System.out.println("expected: "+expected);
        task = define("f(x)=x^3; y= f''''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testdiv() throws Exception{
        expected =1/2d;
        System.out.println("expected: "+expected);
        task = define("f(x)=x/2; y= f'(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testSin() throws Exception{
        expected =Math.sin(x1);
        System.out.println("expected: "+expected);
        task = define("f(x)=sin(x); y= f''''(%.8f)", x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void testFunction() throws Exception{
        expected =2*x1;
        System.out.println("expected: "+expected);
        task = define("f(x)=x^(2)/2;g(x)=x^(2)/2; y= f'(%.8f)+ g'(%.8f)", x1,x1);
        returned = resultOf(task, 7);
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    public void VerkettungsFunktion() throws Exception {
        double a = 3.0;
        double b = 2.0;

        double expected = a * Math.cos(x1) - 2 * b * x1 * Math.sin(b * x1 * x1);
        System.out.println("expected: "+expected);
        task = define("h(u) = %.8f * sin(u) + cos(%.8f * u^2); z = h'(%.8f)" + "", a,b,x1);
        returned = resultOf(task, 7);
        System.out.println(returned);

        assertEquals(expected, returned, delta);
    }



}
