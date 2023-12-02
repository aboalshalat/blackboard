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
    protected static Map<String , FunctionNode> functions = new HashMap<>();
    protected  Map<String, Function<AST<?>, AST<?>>> derivate = new HashMap<>();
    List<String> definierte  = List.of("ln","sin","cos","exp");
   protected Map<String,AST<?>> derivate2 = new HashMap<>();

    public void initStandardDerivate() {
        derivate.put("ln", arg -> new DivideNode(new DoubleValue((double) 1), arg));
        derivate.put("exp", arg -> new FunctionCallNode (new Label( "exp"), List.of(arg)));
        derivate.put("cos", arg -> new TimesNode (new DoubleValue ((double) -1), new FunctionCallNode (new Label( "sin"), List.of(arg))));
        derivate.put("sin", arg -> new FunctionCallNode (new Label( "cos"), List.of(arg)));
        derivate.put("tan", arg -> new DivideNode(new LongValue((long) 1),new PowerNode(new FunctionCallNode(new Label("cos"),List.of(arg)),new LongValue((long) 2))));
        // asin
        // acos
    }
    public void initStandardDerivate2() {
        derivate2.put("ln",new DivideNode(new DoubleValue(1d),refLabel));
    }
    public void setRefLabel(String param){
        refLabel = new Label(param);
    }

    public DerivativeVisitor() {
        super();
        initStandardDerivate();


        // register as Knowledge Source
        // Blackboard blackboard = Blackboard.getInstance();
        // blackboard.register(this);
        // not working devirate
        //DervirateVisitor dv= new DervirateVisitor(this);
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
            case POWER, POWER2 -> res = diveratePower2(n.left(), n.right());
        }
        return res;
    }
    // deveriates a PowerNode

    public AST<?> diveratePower2(AST<?> base, AST<?> exp){
        double power = 0, times = 0;
        boolean returned = false;
        //if (!(exp instanceof  FunctionCallNode || ){
        if (exp instanceof  OperationNode){
            returned = checker((OperationNode) exp);

        }
        if(!(exp instanceof FunctionCallNode || returned == false)){
            power = exp.accept(vl);
            if (power == 0){
                return new DoubleValue(0d);
            }
            times = power;
            --power;
            return new TimesNode(new DoubleValue(times), new PowerNode(base, new DoubleValue(power)) );
            // for variable or functioncall in exp
        }else {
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

    public Boolean checker (OperationNode n){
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
        AST<?> lPrime = node.left().accept(this);
        AST<?> rPrime = node.right().accept(this);
        AST<?> numerator = new MinusNode(new TimesNode(lPrime, node.right()), new TimesNode(node.left(), rPrime));
        return new DivideNode(numerator, new PowerNode(node.right(), new DoubleValue((double) 0)));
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

    @Override
    public AST<?> visit(FunctionCallNode n) {
        String functionname = n.functionName();
        if (definierte.contains(functionname)) {
            AST<?> inFunc = n.values().get(0).accept(this);
            return new TimesNode(derivate.get(n.data()).apply(n.values().get(0)), inFunc);
        }
        vl = new ValueVisitor();
        AST<?> functionBody = null;
        AST<?> diverativeBody = null;
        String param;
        double callValue = n.values().get(0).accept(vl);
        value = callValue;

        String originalFunctionname =functionname.replace("'","");
        if (functions.containsKey(originalFunctionname)){
            functionBody = functions.get(originalFunctionname).body();
            if (functions.get(originalFunctionname).parameters().size() > 1){
                throw new IllegalArgumentException("A Function with more than 1 parameter cannot be diverated");
            }
            param = functions.get(originalFunctionname).parameters().get(0).toString();
            setRefLabel(param);



            diverativeBody = functionBody.accept(this);
            log("Derivative  : %s",diverativeBody);
            functions.put(functionname,new FunctionNode(new Label(functionname),List.of(new Label(param)),diverativeBody));

            return diverativeBody;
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
