package de.fh_muenster.blackboard.analysis;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class IntegratorTest {
    Integrator in = new Integrator();

    double eps = 1e-6;
    @Test
    public void testSin(){
        java.util.function.Function<Double,Double> f = x->Math.sin(x);
        Function function = new Function(f);
        double returned = in.integrate(function,-Math.PI/2,Math.PI/2,eps);
        double expected = Math.cos(Math.PI/2)-Math.cos(Math.PI/2);
        assertEquals(expected,returned, eps);
    }
    @Test
    public void testIdM(){
        java.util.function.Function<Double,Double> f = x->x;
        Function function = new Function(f);
        double returned = in.integrate(function,0,2,eps);
        double expected = 2;
        assertEquals(expected,returned, eps);
    }
}
