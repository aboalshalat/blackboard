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

    public AST<?> createAST(Operation n, AST<?> left, AST<?> right) {
        switch (n) {
            case PLUS:
                return new PlusNode(left,right);
            case MINUS:
                return new MinusNode(left,right);
            case TIMES:
                return new TimesNode(left,right);
            case DIVIDE:
                return new DivideNode(left,right);
            case POWER,POWER2:
                return new PowerNode(left,right);
            default:
                return left;
        }
    }
    @Override
    public AST<?> visit(OperationNode n) {

        AST<?> left = n.left().accept(this);
        AST<?> right = n.right().accept(this);
        Operation op = n.data();
        switch (op) {
            case PLUS:
                // 0 +x = x
                if (left.data().equals(new LongValue(0L).data())){
                    return right;
                    // x + 0 = x
                }else if(right.data().equals(new LongValue(0L).data())){
                    return left;
                }
                break;
            case MINUS:
                // 0 - x = -x
                if (left.data().equals(new LongValue(0L).data())) {
                    return new SignNode(right, Operation.MINUS);
                    // x - 0 = x
                }else if (right.data().equals(new LongValue(0L).data())) {
                    return left;
                }
                // x - x = 0
                else if (left.data().equals(right.data())) {
                    return new LongValue(0L);
                }
                break;

            case TIMES:
                //1 * x = x
                if (left.data().equals(new LongValue(1L).data())) {
                    return right;
                }
                //x * 1 = x
                else if (right.data().equals(new LongValue(1L).data())){
                    return left;
                }
                //x * 0 = 0; 0 * x = 0;
                else if (left.data().equals(new LongValue(0L).data()) || (right.data().equals(new LongValue(0L).data()))){
                    return new LongValue(0L);
                }
                break;

            case DIVIDE:
                // x/1= x
                if (right.data().equals(1L) ) {
                    return left;
                }
                // 1 / 1 = 1
                else if (left.data().equals(1L) && right.data().equals(1L)) {
                    return new LongValue(1L);
                }
                // x / x = 1
                else if (left.data().equals(right.data())) {
                    return  new LongValue(1L);
                }
                break;

            case POWER,POWER2:
                //x^0 = 1;
                if (right.data().equals(new LongValue(0L).data()) ){
                    return new LongValue(new LongValue(1L).data());
                }
                //x^1 = x;
                else if (right.data().equals(new LongValue(1L).data())) {
                    return left;
                }
                // 1 ^ x = 1;
                else if (left.data().equals(new LongValue(1L).data()) ) {
                    return new LongValue(new LongValue(1L).data());
                }
                // 0 ^x = 0
                else if (left.data().equals(new LongValue(0L).data()) ) {
                    return new LongValue(new LongValue(0L).data());
                }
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