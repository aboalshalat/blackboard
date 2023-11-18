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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import de.fh_muenster.blackboard.Blackboard;

/**
 * Very basic simple script parser test.
 */
class ValueVisitorTest {
	double delta = 1.E-14;
	Blackboard blackboard;
	Parser parser;
	ValueVisitor visitor;

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
		blackboard = Blackboard.getInstance();
		visitor = new ValueVisitor();
		parser = new JavaccParser();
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

	@Test
	@Timeout(2)
	void testAddition() throws Exception {
		String task = "  3   +  3.2 + 2";
		double expected = 8.2;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(expected, returned, delta);
	}

	@Test
	@Timeout(2)
	void testArithmetic() throws Exception {
		String task = "  7.5 + 3 * 5 - 2.25";
		double expected = 20.25;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(expected, returned, delta);
	}
	
	// Unsere Tests
	@Test
	@Timeout(2)
	void testMinus() throws Exception {
		String task = "7.5 - 2.0";
		double excpeted = 5.5;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excpeted, returned, delta);
	}
	
	@Test
	@Timeout(2)
	void testMult() throws Exception{
		String task = "6.0 * 3.0";
		double excpeted = 18.0;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excpeted, returned, delta);
	}
	
	@Test
	@Timeout(2)
	void testDiv() throws Exception{
		String task = "6.0 / 3.0";
		double excpeted = 2.0;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excpeted, returned, delta);
	}
	@Test
	@Timeout(2)
	void testPower1() throws Exception{
		String task = "6.0 ^ 2.0";
		double excepted = 36.0;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excepted, returned, delta);
	}
	@Test
	@Timeout(2)
	void testPower2() throws Exception{
		String task = "6.0 ** 2.0";
		double excepted = 36.0;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excepted, returned, delta);
	}
	
	@Test
	@Timeout(2)
	void test() throws Exception{
		String task = "5 + 6.0 * 3.0-4";
		double excpeted = 19.0;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excpeted, returned, delta);
	}
	@Test
	@Timeout(2)
	void signTest() throws Exception{
		String task = "-4";
		double excpeted = -4;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excpeted, returned, delta);
	}

	@Test
	@Timeout(2)
	void testAssign() throws Exception{
		String task = "a = 5; c = a +6;";
		double excpeted = 11;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excpeted, returned, delta);
	}
	@Test
	@Timeout(2)
	void testFirstFunction() throws Exception{
		String task = "f(x)= 5 + x; f(4)";
		double excpeted = 9;
		double returned = blackboard.answer(Double.class, task);
		assertEquals(excpeted, returned, delta);
	}
	@Test
	@Timeout(2)
	void testFunctionComposition() throws Exception{
		String task = "x = 4; f(x)= 10 + x; g(y) = 5 + y * 2; g = f(g(2))";
		double excpeted = 20;

		double returned = blackboard.answer(Double.class, task);
		System.out.printf("returned: %d",returned);
		assertEquals(excpeted, returned, delta);
	}
 
}
