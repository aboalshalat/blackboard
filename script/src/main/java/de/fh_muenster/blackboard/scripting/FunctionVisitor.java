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
                throw new IllegalArgumentException("The Function inputs does not match with the parameters");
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
        throw (new IllegalArgumentException("Functionname not in the Map"));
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


    @Override
    public Function<double[], Double> visit(FunctionCallNode n) {
        //TODO Add the missing Default Functions
        return findFunction(n.functionName());
    }
}
