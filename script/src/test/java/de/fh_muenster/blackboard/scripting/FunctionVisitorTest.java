package de.fh_muenster.blackboard.scripting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.*;

public class FunctionVisitorTest extends ValueVisitorTest {
    @Test
    @Timeout(2)
    void testBasicFunction() throws Exception {
        String task = "f(x)=3*x; x=f(2);";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = 3 * 2;
        assertEquals(expected, returned, delta);
    }
    // fix negative Number
    @Test
    @Timeout(2)
    void testNegativeNumbercall() throws Exception {
        String task = "f(x)=x*3; x=f(-2);";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = -6;
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(2)
    void testFunctionComposition() throws Exception {
        String task = "f(x)=3*x; g(x) = x^2; f(g(3));";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = 27;
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(2)
    void testComposition2() throws Exception {
        String task = "x=5; f(x)=3*x^2; g(x) = 4+x^3; f(g(1));";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = 75;
        assertEquals(expected, returned, delta);
    }
    //TODO Add Functionallity for negativeFunction

    @Test
    @Timeout(2)
    void testNegativeFuction() throws Exception {
        String task = "f(x)=x; g(x) = -f(x); f(g(1));";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = -1;
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(2)
    void testComposition4() throws Exception {
        String task = "f(x)=3*x; g(x) = -f(x); f(g(1));";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = -9;
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(2)
    void testComposition3() throws Exception {
        String task = "x=5; f(x)=3*x^2; g(x) = -f(x); f(g(1));";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = 27;
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(2)
    void testExpressionInFunction() throws Exception{
        String task = "f(x)= 10*x+10; f(10/2)";
        AST<?>  ast= parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 60;
        assertEquals(expected, returned, delta);
    }
    // direct Call not working
    @Test
    @Timeout(2)
    void testPowerFunction() throws Exception{
        String task = "pow(2,3)";
        AST<?>  ast= parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 8;
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(2)
    void testNegativePower() throws Exception{
            String task = "pow(2,-2)";
            AST<?> ast = parser.solve(blackboard, task);
            double returned = ast.accept(visitor);
            double expected = 0.25;
            assertEquals(expected, returned, delta);
    }
    // expected invald
    @Test
    @Timeout(2)
    void testComplexPower() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            String task = "pow(-1,-2)";
            AST<?> ast = parser.solve(blackboard, task);
            double returned = ast.accept(visitor);
        });
    }

    @Test
    @Timeout(2)
    void testInvalidLn() throws Exception{
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            String task = "ln(-1)";
            AST<?> ast = parser.solve(blackboard, task);
            double returned = ast.accept(visitor);
        });
    }

    @Test
    @Timeout(2)
    void testLB() throws Exception {
        String task = "lb(2)";
        double expected = 1;
        AST<?> ast = parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        assertEquals(expected, returned,delta);

    }
    @Test
    @Timeout(2)
    void testInvalidCall() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            String task = "f(x,y)=x+y; x=f(2);";
            AST<?> ast = parser.solve(blackboard, task);
            assertNotNull(ast, "ast is null");
            double returned = ast.accept(visitor);
            double expected = 3 * 2;
            assertEquals(expected, returned, delta);
        });
    }
    @Test
    void testInvalidSinCall() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            String task = "sin(1,2)";
            AST<?> ast = parser.solve(blackboard, task);
            double returned = ast.accept(visitor);
        });
    }
    //TODO Add Functionallity
    @Test
    void testInvalidFunction() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            String task = "f(x) = 100x f(10)";
            AST<?> ast = parser.solve(blackboard, task);
            double returned = ast.accept(visitor);
        });
    }


}
