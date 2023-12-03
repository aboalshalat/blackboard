package de.fh_muenster.blackboard.scripting;

import de.fh_muenster.blackboard.Blackboard;

public class ReduceVisitor implements AstVisitor<AST<?>> {

    static String argument_variable= "x";


    @Override
    public AST<?> visit(LongValue n) {return  n;}
    @Override
    public AST<?> visit(DoubleValue n) {
        return n;
    }

    @Override
    public AST<?> visit(Label n) {
        return n;
    }



    public AST<?> createAST(Operation n, AST<?> operand01, AST<?> operand02) {
        switch (n) {
            case PLUS:
                return new PlusNode(operand01,operand02);
            case MINUS:
                return new MinusNode(operand01,operand02);
            case TIMES:
                return new TimesNode(operand01,operand02);
            case DIVIDE:
                return new DivideNode(operand01,operand02);
            case POWER,POWER2:
                return new PowerNode(operand01,operand02);
            default:
                return operand01;
        }
    }
    @Override
    public AST<?> visit(OperationNode n) {

        AST<?> left = n.left().accept(this);
        AST<?> right = n.right().accept(this);
        Operation op = n.data();
        switch (op) {
            case PLUS:
                if (left.data().equals(new LongValue(0L).data())){
                    return right;
                }else if(right.data().equals(new LongValue(0L).data())) return left;
                break;
            case MINUS:
                if (left.data().equals(new LongValue(0L).data())){return right;
                }else if (right.data().equals(new LongValue(0L).data())){return left;
                }else if (left.data().equals(right.data())){return new LongValue(0L);}
                break;
            case TIMES:
                if (left.data().equals(new LongValue(1L).data())) {return right;}
                else if (right.data().equals(new LongValue(1L).data())){return left;}
                else if (left.data().equals(new LongValue(0L).data()) || (right.data().equals(new LongValue(0L).data()))){
                    return new LongValue(0L);
                }
                break;
            case DIVIDE:
                if (right.data().equals(1L) ) {return left;}
                else if (left.data().equals(1L) && right.data().equals(1L)) {return new LongValue(1L);}
                else if (left.data().equals(right.data())) {return  new LongValue(1L);}
                break;
            case POWER,POWER2:
                if (right.data().equals(new LongValue(0L).data()) ){return new LongValue(new LongValue(1L).data());}
                else if (right.data().equals(new LongValue(1L).data()) )  {return left;}
                else if (left.data().equals(new LongValue(1L).data()) ) {return new LongValue(new LongValue(1L).data());}
                break;
            default:
                break;
        }
        return createAST(op,left,right);
    }



    @Override
    public AST<?> visit(AssignNode n) {
        return n;
    }

    @Override
    public AST<?> visit(FunctionCallNode n) {
        return n;
    }



    @Override
    public AST<?> visit(FunctionNode n) {
        return n;
    }

    @Override
    public AST<?> visit(SignNode n) {
        return n;
    }

    @Override
    public AST<?> visit(BracketNode n) {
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