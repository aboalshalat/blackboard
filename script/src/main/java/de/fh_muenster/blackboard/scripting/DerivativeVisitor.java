package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;

//import java.lang.foreign.VaList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;


public class DerivativeVisitor extends AbstractAstVisitor<AST<?>> {
    private ValueVisitor vl;
    protected Label refLabel;
    protected Map<String, Function<AST<?>, AST<?>>> derivate = new HashMap<>();

    public void initStandardDerivate() {
        derivate.put("ln", arg -> new DivideNode(new DoubleValue((double) 1), arg));
        derivate.put("exp", arg -> new FunctionCallNode (new Label( "exp"), List.of(arg)));
        derivate.put("cos", arg -> new TimesNode (new DoubleValue ((double) -1), new FunctionCallNode (new Label( "sin"), List.of(arg))));
        derivate.put("sin", arg -> new FunctionCallNode (new Label( "cos"), List.of(arg)));
        derivate.put("tan", arg -> new DivideNode(new LongValue((long) 1),new PowerNode(new FunctionCallNode(new Label("cos"),List.of(arg)),new LongValue((long) 2))));
        // asin
        // acos
        //
        // TODO: 28.11.2023  add oder funcs

    }


    public DerivativeVisitor(Label label) {
        super();
        initStandardDerivate();
        vl = new ValueVisitor();
        this.refLabel = label;
        // register as Knowledge Source
        Blackboard blackboard = Blackboard.getInstance();
        blackboard.register(this);
        // not working devirate
        //DervirateVisitor dv= new DervirateVisitor(this);
    }

    public AST<?> deveriate (AST<?> expr){
        if (expr instanceof LongValue || expr instanceof DoubleValue){
            return new DoubleValue(0d);
        }
        if (expr instanceof Label){
            if (((Label) expr).equals(refLabel) ){
                return new DoubleValue(1d);
            }else {
                return visit((Label) expr);
            }
        }
        return expr;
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
        try {
            power = exp.accept(vl);
            if (power == 0){
                return new DoubleValue(0d);
            }
            times = power;
            --power;
            return new TimesNode(new DoubleValue(times), new PowerNode(base, new DoubleValue(power)) );
        }catch (Exception e){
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
        AST<?> inFunc = n.values().get(0).accept(this);
        return new TimesNode(derivate.get(n.data()).apply(n.values().get(0)), inFunc);
    }

    public AST<?> diveratePower(AST<?> base, AST<?> exp){
        if (exp instanceof Label && exp.equals(refLabel)){
            throw new IllegalArgumentException("Need to implement 5 ^ x");
        }
        // case no breakets in exponent
        double power1 = 0, times1 = 0;
        long power2 = 0 , times2 = 0;
        if (exp instanceof Value<?>){
            if (exp instanceof DoubleValue) {
                power1 = ((DoubleValue) exp).getDouble();
                times1 = power1;
                if (power1 == 0) {
                    return new DoubleValue(0d);
                } else {
                    --power1;
                }
            }
            if (exp instanceof LongValue) {
                power2 = ((LongValue) exp).getLong();
                times2 = power2;
                if (power2 == 0) {
                    return new DoubleValue(0d);
                } else {
                    --power2;
                }
            }
        }

        if (base instanceof Label ){
            if(base.equals(refLabel) && exp instanceof DoubleValue) {
                return new TimesNode(new DoubleValue(times1), new PowerNode(base, new DoubleValue(power1)));
            }

            if(base.equals(refLabel) && exp instanceof LongValue) {
                //return new TimesNode(base, exp);
                return new TimesNode(new LongValue(times2), new PowerNode(base, new LongValue(power2)));
            }
        }
        // deveriate a function

        if(base instanceof FunctionCallNode && exp instanceof DoubleValue ){
            return new TimesNode(new DoubleValue(times1), base);
        }
        if(base instanceof FunctionCallNode && exp instanceof LongValue ){
            return new TimesNode(new LongValue(times2), base);
        }
        // for complex exponents like 5 + 4;
        try{
            power1 = exp.accept(vl);
            times1 = power1;
            --power1;
            return new TimesNode(new DoubleValue(times1), new PowerNode(base, new DoubleValue(power1)));
        }catch (Exception e){
            System.out.println("There was a problem to identify the power node");
            e.printStackTrace();
        }
        // if there is no label
        return new DoubleValue(0d);
    }


}
