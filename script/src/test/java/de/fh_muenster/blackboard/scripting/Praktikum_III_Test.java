package de.fh_muenster.blackboard.scripting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Praktikum_III_Test extends Praktikum_II_Test{
    @Test
    @Timeout(1)
    public void testDerivativeOfFractionalFunction() throws Exception {

        // Definieren Sie die Funktion und berechnen Sie die Ableitung
        task = define("f(x) = 5/(3*x) ; y = f'(%.8f)", x1);
        returned = resultOf(task, 7);
        //   System.out.println(returned);

        // Berechnen Sie den Nenner und die erwartete Ableitung

        expected = -(3*5) /Math.pow(x1*3, 2);

        // Überprüfen Sie, ob das Ergebnis der berechneten Ableitung dem erwarteten Ergebnis entspricht
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    public void testFirstPowerFunction() throws Exception {
        expected = 5 * Math.pow(x1, 4);
        System.out.println("expected: "+expected);
        // Definieren Sie die Funktion und berechnen Sie die Ableitung
        task = define("f(x) = x^5 ; y = f'(%.8f)" +
                "", x1);
        returned = resultOf(task, 7);
        //   System.out.println(returned);

        // Berechnen Sie den Nenner und die erwartete Ableitung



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
        expected = Math.cos(x1);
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


}
