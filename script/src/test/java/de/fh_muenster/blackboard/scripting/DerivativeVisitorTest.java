package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
@Disabled
public class DerivativeVisitorTest {
    private double delta = 1.E-14;
    private Blackboard blackboard;
    private Parser parser;
    private DerivativeVisitor visitor;
    private ReduceVisitor reduceVisitor;
    private ValueVisitor valueVisitor;


    @BeforeEach
    void setUp() throws Exception {
        blackboard = Blackboard.getInstance();
        valueVisitor = new ValueVisitor();
        visitor = new DerivativeVisitor();
        reduceVisitor = new ReduceVisitor();
        parser = new JavaccParser();
    }
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=ln(2*x);"})
    void testBasicFunction(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);

    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=ln(2*x);"})
    void testBasicFunction2(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x*x;"})
    void testBasicFunction3(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }



    @ParameterizedTest
    @ValueSource(strings = {"f(x)=sin(x);"})
    void testSin(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x * x;"})
    void testProdRule(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x**3;"})
    void testPower(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x**3 + 2 + 5*x^19;"})
    void testMoreComplexFunction(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^(1);"})
    void testPowerWithBrakets(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }


    //TODO add functionallity for breakets
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^(-2);"})
    void testPower1(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=sin(x)^2;"})
    void testPowerFunctions(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^(-5);"})
    void testNegativePowerFunction(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=5^5;"})
    void testPowerDecimals(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        //assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        assertEquals(new DoubleValue(0d), ast);

        System.out.println(reduced);
    }

// product Rule
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^2*x;"})
    void testPowerOftoX(String task) throws Exception {

        AST<?> ast = parser.solve(blackboard, task);

        assertNotNull(ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);

        System.out.println(reduced);
    }

    // Praktikums Tests
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x**3-4*x-1;"})
    void test1Praktikum3(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> expected = new MinusNode(new TimesNode(new LongValue((long)3),new PowerNode(new Label("x"),new LongValue((long)2))),new LongValue((long)4));
        assertEquals(expected, ast);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }

    //TODO fix divertion of exp()
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=exp(x);"})
    void test2Praktikum3(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
    // test tan
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^(5+6);"})
    void testExpressionsInExponent (String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^(-5);"})
    void testWithNegativeExponent (String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=tan(x);"})
    void testTanDiv(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
    //TODO Fix Tangensdiv
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=sin(x)/cos(x);"})
    void testTan2Div(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=(5+4*x)^(5+4);"})
    void testPowerWithExpressions(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=5^x;"})
    void testPowerWithBase5(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^x;"})
    void testxpowerx(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
//TODO add Functionallity for other Parameters
    @ParameterizedTest
    @ValueSource(strings = {"f(y)=y;"})
    void testOtherParameter(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
    //TODO
    @ParameterizedTest
    @ValueSource(strings = {"f(x,y)=y+x;"})
    void testMoreThenOneParameter(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }

    // TODO Differentiate  Function
    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^sin(x);"})
    void testPowerWithFunction(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=sin(x^2);"})
    void testChainRule(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }

    @ParameterizedTest
    @ValueSource(strings = {"f(x)=x^1;"})
    void testPowerZero(String task) throws Exception {
        AST<?> ast = parser.solve(blackboard, task);
        AST<?> returned = ast.accept(visitor);
        AST<?> reduced = returned.accept(reduceVisitor);
        System.out.println(reduced);
    }
}
