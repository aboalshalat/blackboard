package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class DerivativeVisitor extends AbstractAstVisitor<AST<?>> {
    protected Label refLabel;
    protected Map<String, Function<AST<?>, AST<?>>> derivate = new HashMap<>();

    public void initStandardDerivate() {
        derivate.put("ln", arg -> new DivideNode(new DoubleValue((double) 1), arg));
        derivate.put("exp", arg -> arg);
        derivate.put("cos", arg -> new TimesNode (new DoubleValue ((double) -1), new FunctionCallNode (new Label( "sin"), List.of(arg))));
        derivate.put("sin", arg -> new FunctionCallNode (new Label( "cos"), List.of(arg)));
        // TODO: 28.11.2023  add oder funcs

    }


    public DerivativeVisitor(Label label) {
        super();
        initStandardDerivate();
        this.refLabel = label;
        // register as Knowledge Source
        Blackboard blackboard = Blackboard.getInstance();
        blackboard.register(this);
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
        return new DoubleValue((double) 1);
    }

    @Override
    public AST<?> visit(OperationNode n) {
        AST<?> res = null;
        switch (n.data()) {
            case PLUS -> res = plusRule(n);
            case MINUS -> res = minusRule(n);
            case TIMES -> res = productRule(n);
            case DIVIDE -> res = quotientRule(n);
            case POWER, POWER2 -> res = new TimesNode(n.left().accept(this), n.right().accept(this));
        }
        return res;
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
        return new PlusNode(new TimesNode(lPrime, node.right()), new TimesNode(node.left(), rPrime));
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
}
