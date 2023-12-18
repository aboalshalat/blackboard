package de.fh_muenster.blackboard.scripting;

import jdk.jshell.spi.ExecutionControlProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.w3c.dom.xpath.XPathResult;

import java.awt.geom.Arc2D;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReduceVisitorTest {
    private JavaccParser p;
    private FunctionVisitor fv;
    private ReduceVisitor rv;
    private ValueVisitor vv;

    @BeforeEach
    public void init() {
        p = new JavaccParser();
        fv = new FunctionVisitor();
        rv = new ReduceVisitor();
        vv = new ValueVisitor();
    }

    @Test
    @Timeout(1)
    public void testPowerZero() throws Exception {
        String task = "10^0";
        String task2 = "1";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        System.out.println("expected: " + expected);
        assertEquals(expected, reduced);
    }

    @Test
    @Timeout(1)
    public void testMultiZeroTest() throws Exception {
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
    public void testMinusZero() throws Exception {
        String task = "x+2-0";
        String task2 = "x+2";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }

    @Test
    @Timeout(1)
    public void testPlustZero() throws Exception {
        String task = "x+2+0";
        String task2 = "x+2";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }

    @Test
    @Timeout(1)
    public void testMinusSameExpression() throws Exception {
        String task = "x-x";
        String task2 = "0";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }

    @Test
    @Timeout(1)
    public void testMinusSameExpressio1() throws Exception {
        String task = "(5+10*1) - 15";
        String task2 = "0";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }

    @Test
    public void testDivideByTheSame() throws Exception {
        String task = "x/x";
        String task2 = "1";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }

    @Test
    public void testZeroMinusX() throws Exception {
        String task = "0 - x";
        String task2 = "-x";
        AST<?> parsed = p.parse(task);
        AST<?> reduced = parsed.accept(rv);
        AST<?> expected = p.parse(task2);
        assertEquals(expected, reduced);
    }
}