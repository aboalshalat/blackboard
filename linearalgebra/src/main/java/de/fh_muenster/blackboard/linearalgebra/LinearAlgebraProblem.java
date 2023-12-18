package de.fh_muenster.blackboard.linearalgebra;

public class LinearAlgebraProblem<L,R> {

    public LinearAlgebraProblem(L left, R right, Operation operation){
        this.left = left ;
        this.right = right ;
        this.operation = operation ;
    }

    public enum Operation {PLUS,TIME}
  private final Operation operation;

  private final L left;

  private final R right ;

    public L getLeft() {
        return left;
    }

    public R getRight() {
        return right;
    }

    boolean isMatrixTimeMatrix(){
        return  left instanceof double[][] && right instanceof double[][]  && operation == Operation.TIME ;
    }

    boolean isMatrixPlusMatrix(){
        return  left instanceof double[][] && right instanceof double[][]  && operation == Operation.PLUS ;
    }

    boolean isVectorPlusVector(){
        return  left instanceof double[] && right instanceof double[]  && operation == Operation.PLUS ;
    }

    boolean isVectorTimeVector(){
        return  left instanceof double[] && right instanceof double[]  && operation == Operation.TIME ;
    }
    boolean isMatrixTimeVector(){
        return  (left instanceof double[] && right instanceof double[][]) || (left instanceof double[][] && right instanceof double[])  && operation == Operation.TIME ;
    }

}
