package de.fh_muenster.blackboard.scripting;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;

public class FunctionVisitor{
    public void replaceParams(){

    }

    public Function<double[],Double> eval (FunctionNode n) {
        // saves the values
        //
        //List<String> parameterList = n.parameters().parameters();
        List<AST<String>> paraAstList = n.parameters();
        List<String> parameterList = new ArrayList<String>();
        for (AST<String> a : paraAstList){
            parameterList.add(a.data());
        }

        ValueVisitor visitor = new ValueVisitor();
        // lambda Expression to return the function
        return values -> {
            if (values.length != parameterList.size()) {
                throw new IllegalArgumentException("The Function inputs does not match with the parameters");
            }
            // saves the AssignNodes in the list
            for (int i = 0; i < values.length; ++i) {
                Label variableName = new Label(parameterList.get(i));
                DoubleValue valueOfFunctionInput = new DoubleValue(values[i]);
                AssignNode assignNode = new AssignNode(variableName, valueOfFunctionInput);
                n.childs().add(0, assignNode);
            }
            double value = visitor.visit(n);
            return value;
        };
    }

}
