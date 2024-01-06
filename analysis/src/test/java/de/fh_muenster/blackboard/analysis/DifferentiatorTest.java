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
        Function<Double,Double> f = x->Math.exp(x);
        Fct fct = new Fct(f);
        task = "f(x)=exp(x); y=f'(2);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(fct,2, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDifSin(){
        Function<Double,Double> f = x->Math.sin(x);
        Fct fct = new Fct(f);
        returned = differentiator.differentiate(fct,1, delta);
        expected = 1*Math.cos(1);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDifXPower2(){
        Function<Double,Double> f = x->x*x;
        Fct fct = new Fct(f);
        task = "f(x)=x^2; y=f'(3);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(fct,3, delta);
        assertEquals(expected,returned, delta);
    }
    @Test
    @Timeout(1)
    public void testDiffReverseFunction(){
        Function<Double,Double> f = x->1/x;
        Fct fct = new Fct(f);
        task = "f(x)=1/x; y=f'(2);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(fct,2, delta);
        assertEquals(expected,returned, delta);
    }


    @Test
    @Timeout(1)
    public void testDif(){
        Function<Double,Double> f = x->Math.exp(x);
        Fct fct = new Fct(f);
        task = "f(x)=exp(x); y=f'(2);";
        expected = blackboard.answer(Double.class,task);
        returned = differentiator.differentiate(fct,2, delta);
        assertEquals(expected,returned, delta);
    }
    //test divergent functions
    @Test
    @Timeout(1)
    public void testDifferentiateRandomFunction() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Function<Double, Double> f = x -> Math.random();
            Fct fct = new Fct(f);
            returned = differentiator.differentiate(fct, 0 , delta);
        });
    }
    @Test
    @Timeout(1)
    public void test1DivXByZero(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, ()->{
            Function<Double,Double> f = x->1/x;
            Fct fct = new Fct(f);
            returned = differentiator.differentiate(fct,0,delta);
        });
    }

}
