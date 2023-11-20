package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class FunctionVisitor extends AbstractAstVisitor<Function<double[],Double>>{
    public static Map<String, Function<double[],Double>> functions = new HashMap<>();
    public FunctionVisitor() {
        super();
        // register as Knowlede Source
        Blackboard blackboard = Blackboard.getInstance();
        blackboard.register(this);
    }

    public Function<double[],Double> visit (FunctionNode n) {
        // saves the values
        //
        //List<String> parameterList = n.parameters().parameters();
        List<AST<String>> paraAstList = n.parameters();
        List<String> parameterList = new ArrayList<String>();
        // Extract the Strings from the ASTList
        for (AST<String> a : paraAstList){
            parameterList.add(a.data());
        }
        // creates Value Visitor
        ValueVisitor visitor = new ValueVisitor();

        // lambda Expression to return the function
        Function<double[],Double> func = values -> {
            if (values.length != parameterList.size()) {
                throw new IllegalArgumentException("#args");
            }
            // saves the AssignNodes in the list
            for (int i = 0; i < values.length; ++i) {
                Label variableName = new Label(parameterList.get(i));
                DoubleValue valueOfFunctionInput = new DoubleValue(values[i]);
                AssignNode assignNode = new AssignNode(variableName, valueOfFunctionInput);
                visitor.visit(assignNode);
            }
            return n.body().accept(visitor);
        };
        functions.put(n.functionName.toString(), func);
        return func;
    }
    public Function<double[],Double> findFunction(String fName){
        if (functions.containsKey(fName)){
            return functions.get(fName);
        }
        throw (new IllegalArgumentException("unknown function"));
    }

    @Override
    public Function<double[], Double> visit(LongValue n) {
        return null;
    }

    @Override
    public Function<double[], Double> visit(DoubleValue n) {
        return null;
    }

    @Override
    public Function<double[], Double> visit(Label n) {
        return null;
    }

    @Override
    public Function<double[], Double> visit(OperationNode n) {
        return null;
    }

    @Override
    public Function<double[], Double> visit(AssignNode n) {
        return null;
    }

    @Override
    public Function<double[], Double> visit(SignNode n) {
        return null;
    }

    @Override
    public Function<double[], Double> visit(BracketNode n) {
        return null;
    }

    public void isFunctionCallValid (double[] values, int count){
        if( values.length != count){
            throw new IllegalArgumentException("#args");
        }
    }

    @Override
    public Function<double[], Double> visit(FunctionCallNode n) {
        //TODO Add the missing Default Functions
        // test sin
/*        ArrayList<AST<String> > params = new ArrayList<AST<String>>();
        params.add(new Label("x"));
        PlusNode p =new PlusNode(new DoubleValue(10d), new Label("x"));
        FunctionNode sin = new FunctionNode(new Label("sin"),params,p);*/


        switch (n.functionName().toString()) {

            case "pow":
                return doubles -> {
                    isFunctionCallValid(doubles, 2);
                    // complex Power
                    if (doubles[0] < 0 && (doubles[1] < 1 || doubles[1] > -1) ) {
                        throw new IllegalArgumentException("Complex Power");
                    } else if (doubles[0] == 0 && doubles[1] == 0) {
                        throw new IllegalArgumentException("Invalid Power 0^0");
                    }
                    return Math.pow(doubles[0], doubles[1]);
                };

            case "exp":
                return doubles -> {
                    isFunctionCallValid(doubles, 1);
                    return Math.exp(doubles[0]);
                };

            case "sin":
                return doubles -> {
                    isFunctionCallValid(doubles, 1);
                    return Math.sin(doubles[0]);
                };


            case "cos":
                return doubles -> {
                    isFunctionCallValid(doubles, 1);
                    return Math.cos(doubles[0]);
                };

            case "asin":
                return doubles -> {
                    isFunctionCallValid(doubles, 1);
                    return Math.asin(doubles[0]);
                };


            case "acos":
                return doubles -> {
                    isFunctionCallValid(doubles, 1);
                    return Math.acos(doubles[0]);
                };

            case "ln":
                return doubles -> {
                    isFunctionCallValid(doubles, 1);
                    if (doubles[0] <= 0) {
                        throw new IllegalArgumentException("Illegal ln call");
                    }
                    return Math.log(doubles[0]);
                };

            case "lb":
                return doubles -> {
                    isFunctionCallValid(doubles, 1);
                    if (doubles[0] <= 0) {
                        throw new IllegalArgumentException("Illegal ln call");
                    }
                    return Math.log(doubles[0]) / Math.log(2);
                };

        }
        return findFunction(n.functionName());
    }
}
