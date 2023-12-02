package de.fh_muenster.blackboard.scripting;

import org.junit.jupiter.api.Disabled;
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
    @Test
    @Timeout(2)
    void testRecursiveFunction() throws Exception{
        String task = "sin(sin(sin(sin(0))))";
        AST<?>  ast= parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 0;
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(2)
    void testRecursiveFunc() throws Exception{
        String task = "f(x,y)=y+x^2^2*(x+y); g(x,y,z)=f(x, y)+z; g(2,3,1)";
        AST<?>  ast= parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 84;
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(2)
    void testVaribleReassign() throws Exception{
        String task = "f(x)= 10^x; x = 3; f(x);";
        AST<?>  ast= parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 1000;
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(2)
    void testFunctionReassign() throws Exception{
        String task = "f(x)= 10^x; f(x) = sin(x); f(0);";
        AST<?>  ast= parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 0;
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
            String task = "pow(-1,0.5)";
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
    void testLb() throws Exception {
        String task = "lb(2)";
        double expected = 1;
        AST<?> ast = parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        assertEquals(expected, returned,delta);
    }
    // illegal Functions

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
    @Timeout(2)
    void testInvalidSinCall() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            String task = "sin(1,2)";
            AST<?> ast = parser.solve(blackboard, task);
            double returned = ast.accept(visitor);
        });
    }

    //TODO Add Functionallity

    @Test
    @Timeout(2)
    void testInvalidFunction() throws Exception {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            String task = "n(x) = 100x + n(10); n(10)";
            AST<?> ast = parser.solve(blackboard, task);
            double returned = ast.accept(visitor);
        });
    }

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
    void testFailingTest() throws Exception {
        String task = "f(x)=3*sin(x)+2; x=0.92300000; f(x)";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = 4.392246492726506;
        assertEquals(expected, returned, delta);
    }
    @Test
    @Timeout(1)
    void testFirstDefaultExp() throws Exception{
        String task = "exp(0);";
        AST<?> ast = parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 1;
        assertEquals(expected, returned, delta);
    }

    @Test
    @Timeout(1)
    void  testFunctionDefinition() throws Exception{
        String task = "sin'(x)=cos(x); sin'(0);";
        AST<?> ast = parser.solve(blackboard, task);
        double returned = ast.accept(visitor);
        double expected = 1;
        assertEquals(expected, returned, delta);
    }

}
