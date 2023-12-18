package de.fh_muenster.blackboard.linearalgebra;

import de.fh_muenster.blackboard.Blackboard;
import de.fh_muenster.blackboard.KnowledgeSource;

public class MatrixTimeMatrixExpert  implements KnowledgeSource<LinearAlgebraProblem<double[][],double[][]>, double[][]> {
    @Override
    public boolean canHandle(Blackboard bb, Object task) {
        return task instanceof LinearAlgebraProblem<?,?> && ((LinearAlgebraProblem<?, ?>) task).isMatrixTimeMatrix();
    }

    @Override
    public Object solve(Blackboard bb, Object p) {
        LinearAlgebraProblem<?,?> task = (LinearAlgebraProblem<?, ?>) p;
        return   LinearAlgebra.matParallel_3((double[][])task.getLeft(),(double[][])task.getRight(),true);
    }
}
