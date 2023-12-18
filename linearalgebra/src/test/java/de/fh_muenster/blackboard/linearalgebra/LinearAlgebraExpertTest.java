package de.fh_muenster.blackboard.linearalgebra;

import de.fh_muenster.blackboard.Blackboard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.*;

public class LinearAlgebraExpertTest {
    Blackboard blackboard = Blackboard.getInstance();
    double[][] expected;
    double[][] result;

    @BeforeEach
    public void init() {
        blackboard.register(new LinearAlgebraExpert());
    }

    @Test
    @Timeout(2)
    public void TestMatrixAddition() throws Exception {
        double[][] matrixA = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        double[][] matrixB = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};

        LinearAlgebraProblem<double[][], double[][]> task = new LinearAlgebraProblem<>(matrixA, matrixB, LinearAlgebraProblem.Operation.PLUS);
        result = blackboard.answer(matrixA.getClass(), task);
        expected = new double[][]{{2, 2, 2}, {2, 2, 2}, {2, 2, 2}};
        assertTrue(LinearAlgebra.assertMatrixEquals(expected, result));
    }

    @Test
    @Timeout(2)
    public void testMatrixMultiplication() throws Exception {
        double[][] matrixA = {{2, 2, 2}, {2, 2, 2}, {2, 2, 2}};
        double[][] matrixB = {{2, 2, 2}, {2, 2, 2}, {2, 2, 2}};
        LinearAlgebraProblem<double[][], double[][]> task = new LinearAlgebraProblem<>(matrixA, matrixB, LinearAlgebraProblem.Operation.TIME);
        result = blackboard.answer(matrixA.getClass(), task);
        expected = LinearAlgebra.multiplyMatrices(matrixA, matrixB);
        assertTrue(LinearAlgebra.assertMatrixEquals(expected, result));
    }

    @Test
    @Timeout(2)
    public void testScalarMultiply() throws Exception {
        double[] vecA = {2, 3, 4};
        double[] vecB = {5, 6, 7};
        double result;
        LinearAlgebraProblem<double[], double[]> task = new LinearAlgebraProblem<>(vecA, vecB, LinearAlgebraProblem.Operation.TIME);
        result = blackboard.answer(Double.class, task);
        double expected = LinearAlgebra.multiplyVectors(vecA, vecB);
        assertTrue(LinearAlgebra.areDoublesEqualWithDelta(expected, result));
    }

    @Test
    @Timeout(2)
    public void testVectorAddition() throws Exception {
        double[] vecA = {2, 3, 4};
        double[] vecB = {5, 6, 7};
        double[] result;
        double[] expected;
        LinearAlgebraProblem<double[], double[]> task = new LinearAlgebraProblem<>(vecA, vecB, LinearAlgebraProblem.Operation.PLUS);
        result = blackboard.answer(vecA.getClass(), task);
        expected = LinearAlgebra.addVectors(vecA, vecB);
        assertTrue(LinearAlgebra.areVectorsEqual(expected, result));
    }

    @Test
    @Timeout(2)
    public void testMatrixTimesVector() throws Exception {
        double[] vecA = {2, 4, 4};
        double[][] matrixA = LinearAlgebra.getRandomMatrix(10, 3);
        double[] expected = LinearAlgebra.matrixMultVec(matrixA, vecA);
        double[] result;
        LinearAlgebraProblem<double[][], double[]> task = new LinearAlgebraProblem<>(matrixA, vecA, LinearAlgebraProblem.Operation.TIME);
        result = blackboard.answer(expected.getClass(), task);
        assertTrue(LinearAlgebra.areVectorsEqual(expected, result));
    }
    //TODO Ask if necessary
    /*
    @Test
    @Timeout(2)
    public void testVectorTimesMatrix() throws Exception {
        double[] vecA = {2, 4, 4};
        double[][] matrixA = LinearAlgebra.getRandomMatrix(10, 3);
        double[] expected = LinearAlgebra.matrixMultVec(matrixA, vecA);
        double[] result;
        LinearAlgebraProblem<double[], double[][]> task = new LinearAlgebraProblem<>(vecA,matrixA, LinearAlgebraProblem.Operation.TIME);
        blackboard.write(task);
        result = blackboard.answer(expected.getClass(), task);
        assertTrue(LinearAlgebra.areVectorsEqual(expected, result));
    }
*/
    @Test
    @Timeout(2)
    public void testHilbertMatrixTest(){
        double[][] matrixA, matrixB, expected, result;
        for (int size = 1; size < 7; size++) {
            matrixA = LinearAlgebra.createHilbertMatrix(size);
            matrixB = LinearAlgebra.createHilbertInverse(size);
            expected = LinearAlgebra.matrixIdentity(size);
            LinearAlgebraProblem<double[][], double[][]> task = new LinearAlgebraProblem<>(matrixA, matrixB, LinearAlgebraProblem.Operation.TIME);
            blackboard.write(task);
            result = blackboard.answer(matrixA.getClass(),task);
            assertTrue(LinearAlgebra.assertMatrixEquals(expected,result));
        }
    }
}
