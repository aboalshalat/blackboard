package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;
import de.fh_muenster.blackboard.scripting.AST;
import de.fh_muenster.blackboard.scripting.JavaccParser;
import de.fh_muenster.blackboard.scripting.Parser;
import de.fh_muenster.blackboard.scripting.ValueVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class FunctionVisitorTest {
    double delta = 1.E-14;
    Blackboard blackboard;
    Parser parser;
    ValueVisitor visitor;
    FunctionVisitor fvisitor;

    /**
     * @throws java.lang.Exception
     */
    @BeforeEach
    void setUp() throws Exception {
        blackboard = Blackboard.getInstance();
        visitor = new ValueVisitor();
        parser = new JavaccParser();
        fvisitor = new FunctionVisitor();
    }
    @Test
    @Timeout(2)
    void testFunction(){
        String task = "f(x) = 30*x;f(3)";
        AST<?> ast = parser.solve(blackboard, task);
        System.out.printf("%n %s", ast);
        double returned = ast.accept(visitor);
        double expected = 90;

        assertEquals(expected, returned);
        //double returned = ast.accept(fvisitor);


    }
    @Test
    @Timeout(2)
    void testPlus() throws Exception {
        String task = "  4    +  3.2";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        double returned = ast.accept(visitor);
        double expected = 4 + 3.2;
        assertEquals(expected, returned, delta);
    }
}