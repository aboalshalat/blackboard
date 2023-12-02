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
import java.lang.Math;
import java.util.*;
import java.util.function.Function;

/**
 * 
 */
public class ValueVisitor extends AbstractAstVisitor<Double> {
	public static HashMap<String, Double> previousvars = new HashMap<String, Double>();
	public static Map<String, Stack<AST<?>>> mapstack = new HashMap<>();

	/**
	 * (non-Javadoc)
	 * 
	 * @see de.fh_muenster.blackboard.scripting.AstVisitor#visit(de.fh_muenster.blackboard.scripting.LongValue)
	 */
	@Override
	public Double visit(LongValue n) {
		return n.data().doubleValue();
	}

	/**
	 * (non-Javadoc)
	 * 
	 * @see de.fh_muenster.blackboard.scripting.AstVisitor#visit(de.fh_muenster.blackboard.scripting.DoubleValue)
	 */
	@Override
	public Double visit(DoubleValue n) {
		return n.data();
	}

	/**
	 * (non-Javadoc)
	 * 
	 * @see de.fh_muenster.blackboard.scripting.AstVisitor#visit(de.fh_muenster.blackboard.scripting.OperationNode)
	 */
	@Override
	public Double visit(OperationNode n) {
		double ret = 0;
		double ls = n.left().accept(this);
		double rs = n.right().accept(this);
		Operation op = n.data();
		switch (op) {
		case PLUS:
			ret = ls + rs;
			break;
		case MINUS:
			ret = ls - rs;
			break;
		case DIVIDE:
			if(rs == 0) {
				throw new IllegalArgumentException("division by zero");
			}
			ret = ls / rs;
			break;
		case TIMES:
			ret = ls * rs; 
			break;
		case POWER:
			if(ls < 0 && rs < 1 && rs > -1) {
				throw new IllegalArgumentException("complex number");
			}
			ret = Math.pow(ls, rs);
			break;
		case POWER2:
			if(ls < 0 && rs < 1 && rs > -1) {
				throw new IllegalArgumentException("complex number");
			}
			ret = Math.pow(ls, rs);
			break;
		default:
			throw new IllegalArgumentException("unkown operation: " + op);
		}
		return ret;
	}

	/**
	 * (non-Javadoc)
	 * 
	 * @see de.fh_muenster.blackboard.scripting.AstVisitor#visit(de.fh_muenster.blackboard.scripting.AssignNode)
	 */
	@Override 
	public Double visit(AssignNode n) {
		double value = n.right().accept(this);
		previousvars.put(n.id().data(),value);
		//System.out.format("Value Visitor Return: = %f", value);
		return value;
		
	}

	/**
	 * (non-Javadoc)
	 * 
	 * @see de.fh_muenster.blackboard.scripting.AstVisitor#visit(de.fh_muenster.blackboard.scripting.Label)
	 */
	@Override
	public Double visit(Label n) {
		if (previousvars.containsKey(n.data()))
			return previousvars.get(n.data());
		return 0.5;
	}
	/*
	@Override
	public Double visit(Label n) {
		try {
			AST<?> value= mapstack.get(n.data()).pop();
			if (value.data() instanceof Double || value.data() instanceof Long)
				mapstack.get(n.data()).push(value);
			return value.accept(this);
		}catch(NullPointerException e) {
			System.err.printf("There is no %s Label in the Stack",(String)n.data());
			throw new IllegalArgumentException();
		}
	}
	 */
	
	@Override
	public Double visit(BracketNode b) {
		return b.left().accept(this);
		}

	@Override
	public Double visit(FunctionNode n) {
		return n.body().accept(this);
	}
	/**
	 * (non-Javadoc)
	 * 
	 * reads the SignNode
	 * inverts the double value, if sign is negative else return double value
	 */
	@Override
	public Double visit(SignNode n) {
		double m = n.left().accept(this);
		Operation e = n.getOperation();
		if(e == Operation.MINUS) {
			return (-1)*m;
		}else {
			return m;
		}
	}
	@Override
	public Double visit(FunctionCallNode n) {
		String error;
		FunctionVisitor functionVisitor = new FunctionVisitor();
		Function<double[],Double> function = functionVisitor.visit(n);

		List<AST<?>> values = n.values();
		double[] args = new double[values.size()];

		for (int i = 0; i < args.length ; i++) {
			args[i] = values.get(i).accept(this);
		}
		double result = function.apply(args);

		if(Double.isNaN(result)){
			error = String.format("%s has an illegal input of %s",n.functionName(), Arrays.toString(args));
			throw new IllegalArgumentException(error);
		}
		return result;
	}
}
