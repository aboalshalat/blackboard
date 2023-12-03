package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;

import java.util.IllegalFormatCodePointException;

public class ReduceVisitor implements AstVisitor<AST<?>> {
    @Override
    public AST<?> visit(LongValue n) {
        return n;
    }

    @Override
    public AST<?> visit(DoubleValue n) {
        return n;
    }

    @Override
    public AST<?> visit(Label n) {
        return n;
    }

    public boolean checkEqualsZero(AST<?> node) {
        boolean res = (node instanceof LongValue && node.data().equals((long) 0)) || (node instanceof DoubleValue && node.data().equals((double) 0));
        return res;
    }

    public boolean checkEqualsOne(AST<?> node) {
        return (node instanceof LongValue && node.data().equals((long) 1)) || (node instanceof DoubleValue && node.data().equals((double) 1));
    }

    @Override
    public AST<?> visit(OperationNode n) {
        AST<?> left = n.left().accept(this);
        AST<?> right = n.right().accept(this);

        AST<?> res;
        switch (n.data()) {
            case PLUS:
                if (checkEqualsZero(left)) {
                    res = right;
                } else if (checkEqualsZero(right)) {
                    res = left;
                } else {
                    res = new PlusNode(left, right);
                }
                break;
            case MINUS:
                //TODO Equals => 0;
                if (checkEqualsZero(left)) {
                    res = right;
                } else if (checkEqualsZero(right)) {
                    res = left;
                } else {
                    res = new MinusNode(left, right);
                }
                break;
            case TIMES:
                if (checkEqualsZero(left) || checkEqualsZero(right)) {
                    res = new DoubleValue((double) 0);
                } else if (checkEqualsOne(left)) {
                    res = right;
                } else if (checkEqualsOne(right)) {
                    res = left;
                } else {
                    res = new TimesNode(left, right);
                }
                break;
            case DIVIDE:
                if (checkEqualsOne(right)) {
                    res = left;
                } else {
                    res = new DivideNode(left, right);
                }
                break;
            case POWER, POWER2:
                if (checkEqualsZero(right)) {
                    // x^0=0
                    res = new DoubleValue((double) 1);
                }else if (checkEqualsOne(right)){
                    // x^1=x
                    res = left;
            }
                else {
                    res = new PowerNode(left, right);
                }
                break;
            default:
                res = n;
        }
        return res;
    }


    @Override
    public AST<?> visit(AssignNode n) {
        return null;
    }

    @Override
    public AST<?> visit(SignNode n) {
        return new SignNode(n.childs().get(0).accept(this), n.getOperation());
    }

    @Override
    public AST<?> visit(BracketNode n) {
        return n;
    }

    @Override
    public AST<?> visit(FunctionNode n) {
        return new FunctionNode(n.functionName, n.parameters(), n.childs().get(0).accept(this));
    }

    @Override
    public AST<?> visit(FunctionCallNode n) {
        return n;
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
