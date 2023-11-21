package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class FunctionVisitor extends AbstractAstVisitor<Function<double[],Double>>{
    public static Map<String, Function<double[],Double>> functions = new HashMap<>();
    ValueVisitor vl = new ValueVisitor();
    public FunctionVisitor() {
        super();
        addDefaultFunctions();
        // register as Knowledge Source
         Blackboard blackboard = Blackboard.getInstance();
        blackboard.register(this);

    }
    public void addDefaultFunctions(){
        //power
        Function<double[],Double> pow = x -> {
            isFunctionCallValid(x, 2);
            return Math.pow(x[0], x[1]);
            };
        functions.put("pow",pow);
        // exp
        Function<double[],Double> exp = x -> {
            isFunctionCallValid(x,1);
            return Math.exp(x[0]);
        };
        functions.put("exp",exp);
        // sin
        Function<double[],Double> sin = x -> {
            isFunctionCallValid(x,1);
            return Math.sin(x[0]);
        };
        functions.put("sin",sin);

        // cos
        Function<double[],Double> cos = x -> {
            isFunctionCallValid(x,1);
            return Math.cos(x[0]);
        };
        functions.put("cos",cos);

        // asin
        Function<double[],Double> asin = x -> {
            isFunctionCallValid(x,1);
            return Math.asin(x[0]);
        };
        functions.put("asin",asin);
        // acos
        Function<double[],Double> acos = x -> {
            isFunctionCallValid(x,1);
            return Math.acos(x[0]);
        };
        functions.put("acos",acos);

        // tan
        Function<double[],Double> tan = x -> {
            isFunctionCallValid(x,1);
            return Math.tan(x[0]);
        };
        functions.put("tan",tan);

        // ln
        Function<double[],Double> ln = x -> {
            isFunctionCallValid(x,1);
            return Math.log(x[0]);
        };
        functions.put("ln",ln);

        // lb
        Function<double[],Double> lb = x -> {
            isFunctionCallValid(x,1);
            return Math.log(x[0]) / Math.log(2);
        };
        functions.put("lb",lb);
    }


    public Function<double[],Double> visit (FunctionNode n) {
        // saves the values
        //List<String> parameterList = n.parameters().parameters();
        List<AST<String>> paraAstList = n.parameters();
        List<String> parameterList = new ArrayList<String>();
        // Extract the Strings from the ASTList
        for (AST<String> a : paraAstList){
            parameterList.add(a.data());
        }
        // creates Value Visitor
        ValueVisitor valueVisitor = new ValueVisitor();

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
                valueVisitor.visit(assignNode);
            }
            return n.body().accept(valueVisitor);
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
        //throw new IllegalArgumentException("LongValue not visible by FunctionVisitor");
        return null;
    }

    @Override
    public Function<double[], Double> visit(DoubleValue n) {
        //throw new IllegalArgumentException("DoubleValue not visible by FunctionVisitor");
        return null;
    }

    @Override
    public Function<double[], Double> visit(Label n) {
        return null;
    }

    @Override
    public Function<double[], Double> visit(OperationNode n) {
        //return n.accept(this);
        return null;

    }

    @Override
    public Function<double[], Double> visit(AssignNode n) {
        return n.expr().accept(this);
    }

    @Override
    public Function<double[], Double> visit(SignNode n) {
        //throw new IllegalArgumentException("SignNode not visible by FunctionVisitor");
        return null;
    }

    @Override
    public Function<double[], Double> visit(BracketNode n) {
        //throw new IllegalArgumentException("BracketNode not visible by FunctionVisitor");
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
        /*
        switch (n.functionName().toString()) {
          case "pow":
                return x -> {
                    isFunctionCallValid(x, 2);
                    // complex Power
                    if (x[0] < 0 && (x[1] < 1 || x[1] > -1) ) {
                        throw new IllegalArgumentException("Complex Power");
                    } else if (x[0] == 0 && x[1] == 0) {
                        throw new IllegalArgumentException("Invalid Power 0^0");
                    }
                    return Math.pow(x[0], x[1]);
               };

            case "exp":
                return x -> {
                    isFunctionCallValid(x, 1);
                    return Math.exp(x[0]);
                };

            case "sin":
                return x -> {
                    isFunctionCallValid(x, 1);
                    return Math.sin(x[0]);
                };


            case "cos":
                return x -> {
                    isFunctionCallValid(x, 1);
                    return Math.cos(x[0]);
                };

            case "asin":
                return x -> {
                    if(x[0] < -Math.PI/2 || x[0] > Math.PI/2 ){
                        throw  new IllegalArgumentException("arcsin can only handle 0 <-> π");
                    }
                    isFunctionCallValid(x, 1);
                    return Math.asin(x[0]);
                };


            case "acos":
                return x -> {
                    if(x[0] < 0 || x[0] > Math.PI ){
                        throw  new IllegalArgumentException("arccos can only handle -π/2 <-> π/2");
                    }

                    isFunctionCallValid(x, 1);
                    return Math.acos(x[0]);
                };

            case "ln":
                return x -> {
                    isFunctionCallValid(x, 1);
                    if (x[0] <= 0) {
                        throw new IllegalArgumentException("Illegal ln call");
                    }
                    return Math.log(x[0]);
                };

            case "lb":
                return x -> {
                    isFunctionCallValid(x, 1);
                    if (x[0] <= 0) {
                        throw new IllegalArgumentException("Illegal ln call");
                    }
                    return Math.log(x[0]) / Math.log(2);
                };
        }
*/


        return findFunction(n.functionName());
    }
}
