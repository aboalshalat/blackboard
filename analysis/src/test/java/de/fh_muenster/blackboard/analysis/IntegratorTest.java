package de.fh_muenster.blackboard.analysis;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;


import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IntegratorTest extends AbstractNumericTest{
    Integrator integrator = new Integrator();

    double eps = 1e-6;
    @Test
    @Timeout(1)
    public void testDifExp(){
        Function<Double,Double> f = x->Math.exp(x);
        Fct fct = new Fct(f);
        task = "F(x)=exp(x); y=F(2)-F(1);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(fct,1,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDifSin(){
        Function<Double,Double> f = x->Math.sin(x);
        Fct fct = new Fct(f);
        task = "F(x)=-cos(x); y=F(2)-F(1);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(fct,1,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDifXPower2(){
        Function<Double,Double> f = x->x*x;
        Fct fct = new Fct(f);
        task = "F(x)=(1/3)*x^3; y=F(3)-F(2);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(fct,2,3, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDiffReverseFunction(){
        Function<Double,Double> f = x->1/x;
        Fct fct = new Fct(f);
        task = "F(x)=ln(x); y=F(2)-F(1);";
        expected = blackboard.answer(Double.class,task);
        returned = integrator.integrate(fct,1,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    public void testIdM(){
        java.util.function.Function<Double,Double> f = x->x;
        Fct fct = new Fct(f);
        double returned = integrator.integrate(fct,0,2,eps);
        double expected = 2;
        assertEquals(expected,returned, eps);
    }
    @Test
    public void testIntegrateRandomFunction() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            java.util.function.Function<Double, Double> f = x -> Math.random();
            Fct fct = new Fct(f);
            double returned = integrator.integrate(fct, 0, 2, eps);
        });
    }
    @Test
    public void testPath(){
        integrator.testPath();
    }

}
