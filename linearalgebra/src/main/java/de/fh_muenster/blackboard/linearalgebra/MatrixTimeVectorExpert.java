package de.fh_muenster.blackboard.linearalgebra;

import de.fh_muenster.blackboard.Blackboard;
import de.fh_muenster.blackboard.KnowledgeSource;

public class MatrixTimeVectorExpert implements KnowledgeSource<LinearAlgebraProblem<?,?>, double[][]> {
    @Override
    public boolean canHandle(Blackboard bb, Object task) {
        return task instanceof LinearAlgebraProblem<?,?> && ((LinearAlgebraProblem<?, ?>) task).isMatrixTimeVector();
    }

    @Override
    public Object solve(Blackboard bb, Object p) {
        LinearAlgebraProblem<?,?> task = (LinearAlgebraProblem<?, ?>) p;
        if (task.getLeft() instanceof double[][]){
        return   LinearAlgebra.matrixMultVec((double[][])task.getLeft(),(double[])task.getRight());
        }else {
            return   LinearAlgebra.matrixMultVec((double[][])task.getRight(),(double[])task.getLeft());
        }
    }
}
