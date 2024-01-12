package de.fh_muenster.blackboard.analysis;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;


import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IntegratorTest extends AbstractNumericTest{
    Integrator integrator = new Integrator();

    @Test
    @Timeout(1)
    public void testDifExp(){
        Function<double[],Double> f = x->Math.exp(x[0]);
        task = "F(x)=exp(x); y=F(2)-F(1);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(f,1,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDifSin(){
        Function<double[],Double> f = x->Math.sin(x[0]);
        task = "F(x)=-cos(x); y=F(2)-F(1);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(f,1,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDifXPower2(){
        Function<double[],Double> f = x->x[0]*x[0];
        task = "F(x)=(1/3)*x^3; y=F(3)-F(2);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(f,2,3, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDiffReverseFunction(){
        Function<double[],Double> f = x->1/x[0];
        task = "F(x)=ln(x); y=F(2)-F(1);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(f,1,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    public void testIdM(){
        Function<double[],Double> f = x->x[0];
        double returned = integrator.integrate(f,0,2,delta);
        double expected = 2;
        assertEquals(expected,returned, delta);
    }
    @Test
    public void testIntegrateRandomFunction() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Function<double[], Double> f = x -> Math.random();
            double returned = integrator.integrate(f, 0, 2, delta);
        });
    }
    @Test
    public void testDifferentiateSinAndIntegrateInEpsilonPrecision(){
        task = "f(x)=sin(x); f'(x);";
        Function<double[], Double> difFunction = blackboard.answer(Function.class, task);
        returned = integrator.integrate(difFunction,0,2,delta);
        task = "f(x)=sin(x); f(2);";
        expected = blackboard.answer(Double.class,task);
        assertEquals(expected,returned,delta);
    }

    @Test
    @Disabled
    public void testIntegrateTanAndIntegrateInEpsilonPrecision(){
        task = "f(x)=tan(x); f'(x);";
        Function<double[], Double> difFunction = blackboard.answer(Function.class, task);
        returned = integrator.integrate(difFunction,0,1,delta);
        task = "f(x)=tan(x); f(1);";
        expected = blackboard.answer(Double.class,task);
        assertEquals(expected,returned,delta);
    }

    @Test
    public void testIntegrateTan2AndIntegrateInEpsilonPrecision(){
        task = "f(x)=-ln(cos(x));f'(x)";
        Function<double[], Double> difFunction = blackboard.answer(Function.class, task);
        returned = integrator.integrate(difFunction,0, 1,delta);
        task = "f(x)=-ln(cos(x)); f(1);";
        expected = blackboard.answer(Double.class,task);
        assertEquals(expected,returned,delta);
    }
    @Test
    public void testDifferentiatTan2AndIntegrateInEpsilonPrecision(){
        String task = "f(x)=-sin(x); f'(x)";
        Function<double[], Double> difFunction = blackboard.answer(Function.class, task);
        double returned = integrator.integrate(difFunction,0,1,delta);
        task = "f(x)=-sin(x); f(1);";
        double expected = blackboard.answer(Double.class,task);
        assertEquals(expected,returned,delta);
    }
}
