package de.fh_muenster.blackboard.analysis;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DifferentiatorTest {
    Differentiator differentiator = new Differentiator();
    double eps = 1e-6;

    @Test
    public void testDifSin(){
        java.util.function.Function<Double,Double> f = x->Math.sin(x);
        Function function = new Function(f);
        double returned = differentiator.differentiate(function,1,eps);
        double expected = 1*Math.cos(1);
        assertEquals(expected,returned, eps);
    }
}
