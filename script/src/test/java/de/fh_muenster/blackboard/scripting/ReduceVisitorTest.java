package de.fh_muenster.blackboard.scripting;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.w3c.dom.xpath.XPathResult;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReduceVisitorTest {
    private JavaccParser p;
    private FunctionVisitor fv;
    private ReduceVisitor rv;
    @BeforeEach
    public void init(){
        p = new JavaccParser();
        fv = new FunctionVisitor();
        rv = new ReduceVisitor();
    }


    @Test
    @Timeout(1)
    public void testPowerZero() throws Exception {
        String task = "10^0";
        String task2 = "1";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        System.out.println("reduced: "+reduced);
        AST<?> expected = p.parse(task2);
        System.out.println("expected: "+expected);
        assertEquals(expected, reduced);
    }

    @Test
    @Timeout(1)
    public void testMultZeroTest() throws Exception {
        String task = "x * 0 + y";
        String task2 = "y";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }

    @Test
    @Timeout(1)
    public void testDivideByOne() throws Exception {
        String task = "x/1";
        String task2 = "x";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }

    @Test
    @Timeout(1)
    public void testPower1() throws Exception {
        String task = "x^1";
        String task2 = "x";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
    @Test
    @Timeout(1)
    public void testPower0() throws Exception {
        String task = "(x+2-1)^0";
        String task2 = "1";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
    @Test
    @Timeout(1)
    public void testMinus0() throws Exception {
        String task = "x+2-0";
        String task2 = "x+2";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
    @Test
    @Timeout(1)
    public void testPlust0() throws Exception {
        String task = "x+2+0";
        String task2 = "x+2";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
    @Test
    @Timeout(1)
    public void testMinusSameExpression1() throws Exception {
        String task = "x-x";
        String task2 = "0";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
    @Test
    @Timeout(1)
    public void testMinusSameExpression2() throws Exception {
        String task = "(5+10*1) - 15";
        String task2 = "0";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
    @Test
    public void tetDivideByTheSame() throws Exception {
        String task = "x/x";
        String task2 = "1";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
    @Test
    public void testZeroMinusX() throws Exception {
        String task = "-x";
        String task2 = "-x";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
}
