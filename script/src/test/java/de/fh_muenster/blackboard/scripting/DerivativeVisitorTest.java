package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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
        visitor = new DerivativeVisitor(new Label("x"));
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

}
