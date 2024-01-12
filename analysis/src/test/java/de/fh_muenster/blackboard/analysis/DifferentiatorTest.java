package de.fh_muenster.blackboard.analysis;
import de.fh_muenster.blackboard.Blackboard;
import de.fh_muenster.blackboard.scripting.JavaccParser;
import de.fh_muenster.blackboard.scripting.Parser;
import de.fh_muenster.blackboard.scripting.ValueVisitor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class DifferentiatorTest extends AbstractNumericTest {

    Differentiator differentiator = new Differentiator();

    @Test
    @Timeout(1)
    public void testDifExp(){
        Function<double[],Double> f = x->Math.exp(x[0]);
        task = "f(x)=exp(x); y=f'(2);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(f,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDifSin(){
        Function<double[],Double> f = x->Math.sin(x[0]);
        double x1;
        for (int i = 0; i < 20; i++) {
            x1 = Math.random();
            returned = differentiator.differentiate(f,x1, delta);
            expected = 1*Math.cos(x1);
            assertEquals(expected,returned, delta);
        }
    }
    @Test
    @Timeout(1)
    public void testDifCos(){
        Function<double[],Double> f = x->Math.cos(x[0]);
        double x1;
        for (int i = 0; i < 20; i++) {
            x1 = Math.random();
            returned = differentiator.differentiate(f,x1, delta);
            expected = -1*Math.sin(x1);
            assertEquals(expected,returned, delta);
        }
    }
    @Test
    @Timeout(1)
    public void testDifXPower2(){
        Function<double[],Double> f = x->x[0]*x[0];
        task = "f(x)=x^2; y=f'(3);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(f,3, delta);
        assertEquals(expected,returned, delta);
    }

    @Test
    @Timeout(1)
    public void testDiffReverseFunction(){
        Function<double[],Double> f = x->1/x[0];
        task = "f(x)=1/x; y=f'(2);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(f,2, delta);
        assertEquals(expected,returned, delta);
    }

    @Test
    @Timeout(1)
    public void testDif(){
        Function<double[],Double> f = x->Math.exp(x[0]);
        
        task = "f(x)=exp(x); y=f'(2);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(f,2, delta);
        assertEquals(expected,returned, delta);
    }
    //test divergent functions
    @Test
    @Timeout(1)
    public void testDifferentiateRandomFunction() throws Exception{
        assertThrows(IllegalArgumentException.class, () -> {
            Function<double[], Double> f = x -> Math.random();
            returned = differentiator.differentiate(f, 0 , delta);
        });
    }
    @Test
    @Timeout(1)
    public void test1DivXByZero(){
        assertThrows(IllegalArgumentException.class, ()->{
            Function<double[],Double> f = x->1/x[0];
            returned = differentiator.differentiate(f,0,delta);
        });
    }
    @Test
    public void testDifferentiateTan2AndIntegrateInEpsilonPrecision(){
        task = "f(x)=-ln(cos(x));";
        Function<double[], Double> function = blackboard.answer(Function.class, task);
        returned = differentiator.differentiate(function,1,delta);
        task = "f(x)=tan(x); f(1);";
        expected = blackboard.answer(Double.class,task);
        assertEquals(expected,returned,delta);
    }
    @Test
    public void testDifferentiateTanAndIntegrateInEpsilonPrecision(){
        task = "f(x)=tan(x);";
        Function<double[], Double> function = blackboard.answer(Function.class, task);
        returned = differentiator.differentiate(function,1,delta);
        task = "f(x)=tan(x); f'(1);";
        expected = blackboard.answer(Double.class,task);
        assertEquals(expected,returned,delta);
    }
}
