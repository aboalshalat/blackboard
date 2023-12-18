/*
 * Project: script
 *
 * Copyright (c) 2023, Prof. Dr. Nikolaus Wulff University of Applied Sciences,
 * Muenster, Germany Lab for computer sciences (Lab4Inf).
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 *
 */
package de.fh_muenster.blackboard.scripting;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import de.fh_muenster.blackboard.Blackboard;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Very basic simple script parser test.
 */

class StringVisitorTest {
    Blackboard blackboard;
    Parser parser;

    StringVisitor visitor;

    FunctionVisitor functionVisitor;
    ValueVisitor valueVisitor;

    /**
     * @throws java.lang.Exception
     */
    @BeforeEach
    void setUp() throws Exception {
        visitor = new StringVisitor();
        blackboard = Blackboard.getInstance();
        parser = new JavaccParser();
        valueVisitor = new ValueVisitor();
        functionVisitor = new FunctionVisitor();
    }

    @Test
    @Timeout(2)
    void testPlusAst() throws Exception {
        String task = " 4 + 3.2";
        AST<?> ast = parser.solve(blackboard, task);
        assertNotNull(ast, "ast is null");
        String returned = ast.accept(visitor);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    @Test
    @Timeout(2)
    void testPlus() throws Exception {
        String task = " 4 + 3.2";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    // Test Mult
    @Test
    @Timeout(2)
    void testMult() throws Exception {
        String task = " 4 * 3.2";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    // Test Divide
    @Test
    @Timeout(2)
    void testDivide() throws Exception {
        String task = "  4.0   /   2";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    // Test Power
    @Test
    @Timeout(2)
    void testPower() throws Exception {
        String task = "  4.0  ^   2";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    // Test Power2
    @Test
    @Timeout(2)
    void testPower1() throws Exception {
        String task = "  4.0   **   2";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    //bracket Test
    @Test
    @Disabled
    @Timeout(2)
    void testBracket() throws Exception {
        String task = "4 * (4 + 5)";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    //Braket Test
    @Test
    @Timeout(2)
    void illegalBracket() {
        Exception exeption = assertThrows(IllegalArgumentException.class, () -> {
            String task = "4 * 6 + 4 - 5)";
            String returned = blackboard.answer(String.class, task);
            String expected = task.replace(" ", "");
            assertEquals(expected, returned);
        });
    }

    @Test
    @Timeout(2)
    void illegalBracket2() {
        Exception exeption = assertThrows(IllegalArgumentException.class, () -> {
            String task = "(4 + 6 + 4 - 5";
            String returned = blackboard.answer(String.class, task);
            String expected = task.replace(" ", "");
            assertEquals(expected, returned);
        });
    }

    // signTests
    @Test
    @Timeout(2)
    void testNegativeSign() throws Exception {
        String task = " -4";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    @Test
    @Timeout(2)
    void testNegativeSign2() throws Exception {
        String task = " +4";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    //todo fix
    @Test
    @Disabled
    @Timeout(2)
    void testNegativeSign3() throws Exception {
        String task = "5 + 5 + 4";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    @Test
    @Timeout(2)
    void testMultiNegativeSigns() throws Exception {
        String task = "-5--6";
        String returned = blackboard.answer(String.class, task);
        String expected = task.replace(" ", "");
        assertEquals(expected, returned);
    }

    @Test
    @Timeout(2)
    void testValueVisitor() throws Exception {
        String task = "4 + 5;";
        Object returned = blackboard.answer(Double.class, task);
        assertNotNull(returned);
    }

    @Test
    @Timeout(2)
    void testParser() throws Exception {
        String task = "4 + 5;";
        Object returned = blackboard.answer(AST.class, task);
        assertNotNull(returned);
    }

    @Test
    @Timeout(2)
    void testFunctionTest() throws Exception {
        String task = "f(x)=x;";
        Object returned = blackboard.answer(Function.class, task);
        assertNotNull(returned);
    }


}
