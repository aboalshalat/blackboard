package de.fh_muenster.blackboard.linearalgebra;

import de.fh_muenster.blackboard.Blackboard;
import de.fh_muenster.blackboard.KnowledgeSource;

public class LinearAlgebraExpert implements KnowledgeSource<LinearAlgebraProblem<?, ?>, Object> {

    public LinearAlgebraExpert() {
        Blackboard.getInstance().register(this);
    }

    private final MatrixPlusMatrixExpert matrixPlusMatrixExpert = new MatrixPlusMatrixExpert();
    private final MatrixTimeMatrixExpert matrixTimeMatrixExpert = new MatrixTimeMatrixExpert();
    private final VectorPlusVectorExpert vectorPlusVectorExpert = new VectorPlusVectorExpert();
    private final VectorTimeVectorExpert vectorTimeVectorExpert = new VectorTimeVectorExpert();
    private final MatrixTimeVectorExpert matrixTimeVectorExpert = new MatrixTimeVectorExpert();

    @Override
    public boolean canHandle(Blackboard bb, Object task) {
        return task instanceof LinearAlgebraProblem<?, ?>;
    }

    @Override
    public Object solve(Blackboard bb, Object p) {
        LinearAlgebraProblem<?, ?> task = (LinearAlgebraProblem<?, ?>) p;

        if (matrixPlusMatrixExpert.canHandle(bb,task)) {
            return matrixPlusMatrixExpert.solve(bb, task);
        } else if (matrixTimeMatrixExpert.canHandle(bb,task)) {
            return matrixTimeMatrixExpert.solve(bb, task);
        } else if (vectorPlusVectorExpert.canHandle(bb,task)) {
            return vectorPlusVectorExpert.solve(bb, task);
        } else if (vectorTimeVectorExpert.canHandle(bb,task)) {
            return vectorTimeVectorExpert.solve(bb, task);
        } else if (matrixTimeVectorExpert.canHandle(bb,task)) {
            return matrixTimeVectorExpert.solve(bb, task);
        } else  {
            throw new IllegalArgumentException("Illegal case");
        }
    }
}
