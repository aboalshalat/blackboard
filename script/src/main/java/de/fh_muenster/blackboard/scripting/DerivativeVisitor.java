package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;

//import java.lang.foreign.VaList;
// import java.lang.foreign.SymbolLookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static de.fh_muenster.blackboard.Blackboard.log;


public class DerivativeVisitor implements AstVisitor<AST<?>> {
    private ValueVisitor vl;
    protected static Label refLabel;
    protected static double value;
    protected static  String count="'";
    protected static Map<String , FunctionNode> functions = new HashMap<>();
    protected  Map<String, Function<AST<?>, AST<?>>> derivate = new HashMap<>();
    //TODO add Missing Functions asin, acos, atan
    List<String> definedFunctions = List.of("ln","sin","cos","exp", "tan", "asin", "sqrt", "atan","acos");
   protected Map<String,AST<?>> derivate2 = new HashMap<>();

    public void initStandardDerivate() {
        derivate.put("ln", arg -> new DivideNode(new DoubleValue((double) 1), arg));
        derivate.put("exp", arg -> new FunctionCallNode (new Label( "exp"), List.of(arg)));
        derivate.put("cos", arg -> new TimesNode (new DoubleValue ((double) -1), new FunctionCallNode (new Label( "sin"), List.of(arg))));
        derivate.put("sin", arg -> new FunctionCallNode (new Label( "cos"), List.of(arg)));
        derivate.put("tan", arg -> new DivideNode(new LongValue((long) 1),new PowerNode(new FunctionCallNode(new Label("cos"),List.of(arg)),new LongValue((long) 2))));
        derivate.put("asin", arg -> new DivideNode(new DoubleValue(1d),new FunctionCallNode(new Label("sqrt"),List.of(new MinusNode(new DoubleValue(1d),new PowerNode(arg,new DoubleValue(2d)))))));
        derivate.put("sqrt", arg -> new TimesNode(new DivideNode(new DoubleValue(1d),new DoubleValue(2d)),new PowerNode(arg,new DivideNode(new DoubleValue(1d), new DoubleValue(2d)))));
        derivate.put("atan",arg -> new DivideNode(new DoubleValue(1d), new PlusNode(new DoubleValue(1d),new PowerNode(arg,new DoubleValue(2d)))));
        derivate.put("acos", arg -> new TimesNode(new DoubleValue(-1d), new DivideNode(new DoubleValue(1d),new FunctionCallNode(new Label("sqrt"),List.of(new MinusNode(new DoubleValue(1d),new PowerNode(arg,new DoubleValue(2d))))))));
        // asin
        // acos
    }
    public void setRefLabel(String param){
        refLabel = new Label(param);
    }

    public DerivativeVisitor() {
        super();
        initStandardDerivate();
    }

    @Override
    public AST<?> visit(LongValue n) {
        return new LongValue((long) 0);
    }

    @Override
    public DoubleValue visit(DoubleValue n) {
        return new DoubleValue((double) 0);
    }

    @Override
    public DoubleValue visit(Label n) {
        if(n.equals(refLabel)){
            return new DoubleValue( 1d);
        }
        return new DoubleValue(0d);
    }

    @Override
    public AST<?> visit(OperationNode n) {
        AST<?> res = null;
        switch (n.data()) {
            case PLUS -> res = plusRule(n);
            case MINUS -> res = minusRule(n);
            case TIMES -> res = productRule(n);
            case DIVIDE -> res = quotientRule(n);
            case POWER, POWER2 -> res = derivativePower(n.left(), n.right());
        }
        return res;
    }
    // deveriates a PowerNode

    public AST<?> derivativePower(AST<?> base, AST<?> exp){
        double power = 0, times = 0;
        boolean returned = false;
        if ((base instanceof DoubleValue || base instanceof  LongValue) && (exp instanceof DoubleValue || exp instanceof LongValue)){
            return new LongValue( 0L);

        } else if ((base instanceof OperationNode || base instanceof SignNode || base instanceof BracketNode) && (exp instanceof DoubleValue || exp instanceof  LongValue || exp instanceof  OperationNode || exp instanceof  SignNode || exp instanceof  BracketNode)) {

            if ( base instanceof OperationNode && !isLabelOrFunctionCall((OperationNode) exp) || exp instanceof OperationNode &&!isLabelOrFunctionCall((OperationNode) base)){
                return new LongValue( 0L);
            }
        }
        else
        //if (!(exp instanceof  FunctionCallNode || ){
        if(exp instanceof LongValue || exp instanceof  DoubleValue){
            power = exp.accept(vl);
            if (power == 0){
                return new DoubleValue(0d);
            }
            times = power;
            --power;
            return new TimesNode(new DoubleValue(times), new PowerNode(base, new DoubleValue(power)) );
        }

        if (exp instanceof  OperationNode){
            returned = isLabelOrFunctionCall((OperationNode) exp);
        }
        if(returned){
            power = exp.accept(vl);
            if (power == 0){
                return new DoubleValue(0d);
            }
            times = power;
            --power;
            return new TimesNode(new DoubleValue(times), new PowerNode(base, new DoubleValue(power)) );
            // for variable or functioncall in exp
        }else {
            if (base.accept(vl) <= 0){
                throw new IllegalArgumentException("Illegal ln call with value <= 0");
            }
            AST<?> lnTerm = new TimesNode(new FunctionCallNode(new Label("ln"),List.of(base)), exp) ;
            AST<?> difLnTerm = lnTerm.accept(this);
            return new TimesNode(difLnTerm,new PowerNode(base,exp));
        }
    }

    private AST<?> plusRule(OperationNode node) {
        return new PlusNode(node.left().accept(this), node.right().accept(this));
    }

    private AST<?> minusRule(OperationNode node) {
        return new MinusNode(node.left().accept(this), node.right().accept(this));
    }

    private AST<?> productRule(OperationNode node) {
        AST<?> lPrime = node.left().accept(this);
        AST<?> rPrime = node.right().accept(this);
        return new PlusNode(new TimesNode((lPrime), node.right()), new TimesNode(node.left(),(rPrime)));
    }

    public Boolean isLabelOrFunctionCall(OperationNode n){
        if ((n.left() instanceof  FunctionCallNode || n.left().equals(refLabel))){
            n.left().accept(vl);
            return true ;
        }

        else if ((n.right() instanceof  FunctionCallNode || n.right().equals(refLabel))) {
            n.right().accept(vl);
            return true;
        } else
            return false;
    }


    private AST<?> quotientRule(OperationNode node) {
        AST<?> leftTerm = node.left().accept(this);
        AST<?> rightTerm = node.right().accept(this);
        if (node.right().data().equals(0))
            throw new IllegalArgumentException("denominator is zero");
        AST<?> leftFactor =new TimesNode(leftTerm,node.right());
        AST<?> rightFactor =new TimesNode(node.left(),rightTerm);
        AST<?> counter =new MinusNode(leftFactor,rightFactor);
        AST<?> denominator =new PowerNode(node.right(),new LongValue(2L));
        return new DivideNode(counter,denominator);
    }

    @Override
    public AST<?> visit(AssignNode n) {
        System.out.println("Unable to derive assignment");
        assert false;
        return null;
    }

    @Override
    public AST<?> visit(SignNode n) {
        return new SignNode(n.childs().get(0).accept(this), n.data());
    }

    @Override
    public AST<?> visit(BracketNode n) {
        return new BracketNode(n.childs().get(0).accept(this));
    }

    @Override
    public FunctionNode visit(FunctionNode n) {
        return new FunctionNode(new Label(n.id() + "'"), n.parameters(), n.childs().get(0).accept(this));
    }
    public static String removeStringFromEnd(String a, String b) {
        if (a != null && b != null && a.endsWith(b)) {
            return a.substring(0, a.length() - b.length());
        }
        return a;
    }


    @Override
    public AST<?> visit(FunctionCallNode n) {
        String functionname = n.functionName();
        if (definedFunctions.contains(functionname)) {
            // chain rule
            AST<?> inFunc = n.values().get(0).accept(this);
            return new TimesNode(derivate.get(n.data()).apply(n.values().get(0)), inFunc);
        }

        // Value Visitor to get expression
        vl = new ValueVisitor();
        AST<?> functionBody = null;
        AST<?> derivativeBody = null;
        // from the parent function
        String param;
        // validate function input and create a double value
        double callValue = n.values().get(0).accept(vl);
        value = callValue;

        // TODO Replace the right strings
        String originalFunctionname = removeStringFromEnd(functionname,count);
        //String originalFunctionname = functionname.replace(count,"");
        //String originalFunctionname = functionname.replace("'","");
        // search for the original function
        if (functions.containsKey(originalFunctionname)){
            functionBody = functions.get(originalFunctionname).body();
            // check if t he function only has one parameter
            if (functions.get(originalFunctionname).parameters().size() > 1){
                throw new IllegalArgumentException("A Function with more than 1 parameter cannot be diverated");
            }

            // set the variable to Derivative to
            param = functions.get(originalFunctionname).parameters().get(0).toString();
            setRefLabel(param);

            ReduceVisitor rv = new ReduceVisitor();

            derivativeBody = functionBody.accept(this);
            // reduce Body
            derivativeBody = derivativeBody.accept(rv);
            log("diverativeFunctionName: %s : %s",originalFunctionname+"'",derivativeBody);
            //functions.put(functionname,new FunctionNode(new Label(functionname),List.of(new Label(param)),derivativeBody));
            functions.put(originalFunctionname+"'",new FunctionNode(new Label(originalFunctionname+"'"),List.of(new Label(param)),derivativeBody));

            return derivativeBody;
        }

        return functionBody;
        //AST<?> inFunc = n.values().get(0).accept(this);
        //return new TimesNode(derivate.get(n.data()).apply(n.values().get(0)), inFunc);
    }


    @Override
    public boolean canHandle(Blackboard bb, Object task) {
        return false;
    }

    @Override
    public Object solve(Blackboard bb, Object p) {
        return null;
    }
}
