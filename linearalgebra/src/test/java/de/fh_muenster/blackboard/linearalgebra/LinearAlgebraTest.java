package de.fh_muenster.blackboard.linearalgebra;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.*;

public class LinearAlgebraTest {
    double[][] expected;
    double[][] result;

    @Test
    @Timeout(2)
    public void TestMatrixAdd() throws Exception{
        double[][] matrixA= {{1,1,1},{1,1,1},{1,1,1}};
        double[][] matrixB= {{1,1,1},{1,1,1},{1,1,1}};
        expected = new double[][]{{2,2,2},{2,2,2},{2,2,2}};
        result = LinearAlgebra.matrixAdd(matrixA,matrixB);
        assertTrue(LinearAlgebra.assertMatrixEquals(expected,result));
    }
    @Test
    @Timeout(2)
    public void testHilbertMatrix() throws Exception{
        for (int size = 1; size < 7; size++){
            double[][] hilbertMatrix = LinearAlgebra.createHilbertMatrix(size);
            double[][] hilbertInverseMatrix = LinearAlgebra.createHilbertInverse(size);
            expected = LinearAlgebra.matrixIdentity(size);
            result = LinearAlgebra.multiplyMatrices(hilbertMatrix,hilbertInverseMatrix);
            assertTrue(LinearAlgebra.assertMatrixEquals(expected,result));
            result = LinearAlgebra.matParallel_3(hilbertMatrix,hilbertInverseMatrix,true);
            assertTrue(LinearAlgebra.assertMatrixEquals(expected,result));
            result = LinearAlgebra.matParallel_2(hilbertMatrix,hilbertInverseMatrix,true);
            assertTrue(LinearAlgebra.assertMatrixEquals(expected,result));
            result = LinearAlgebra.matSeriell_3(hilbertMatrix,hilbertInverseMatrix);
            assertTrue(LinearAlgebra.assertMatrixEquals(expected,result));
        }
    }
    @Test
    @Timeout(2)
    public void testMatrixVecMultiplication() throws Exception{
        double[] vecA = {2,1,2};
        double[][] matrixA = {{2,4,2},{3,2,5}};
        double[] vecResult = LinearAlgebra.matrixMultVec(matrixA,vecA);
        double[] vecExpected = {12,18};
        assertTrue(LinearAlgebra.areVectorsEqual(vecExpected,vecResult));
    }
    @Test
    @Timeout(2)
    public void testVectorAddition() throws Exception{
        double[] vectorA = {2,3,4};
        double[] vectorB = {4,5,6};
        double[] expected = {6,8,10};
        double[] result = LinearAlgebra.addVectors(vectorA, vectorB);
        assertTrue(LinearAlgebra.areVectorsEqual(expected,result));
    }


    @Test
    @Timeout(2)
    public void testDifferentDimension()throws Exception{
        double[][] matrix3x2 = {{1,2},{3,4},{5,6}};
        double[][] matrix2x3 = {{1,2,3},{4,5,6}};
        double[][] expected = LinearAlgebra.multiplyMatrices(matrix2x3,matrix3x2);
        double[][] result = LinearAlgebra.matParallel_3(matrix2x3,matrix3x2,true);
        assertTrue(LinearAlgebra.assertMatrixEquals(expected,result));
    }
    // testInvalid Addition
    @Test
    @Timeout(2)
    public void testInvalidAddition()throws Exception{
        assertThrows(IllegalArgumentException.class,() -> {
            double[][] matrix3x3_invalid = {{1, 2,4}, {3, 4, 5}, {5, 6,6,7}};
            double[][] matrix3x3 = {{1, 2, 3}, {4, 5, 6},{3,4,5}};
            double[][] result = LinearAlgebra.matrixAdd(matrix3x3, matrix3x3_invalid);
        });
    }
    @Test
    @Timeout(2)
    public void testInvalidAdditionDifferntDimensions()throws Exception{
        assertThrows(IllegalArgumentException.class,() -> {
            double[][] matrix3x3_invalid = {{1, 2,4}, {3, 4, 5}, {5, 6,7}};
            double[][] matrix3x4 = {{1, 2, 3}, {4, 5, 6},{3,4,5},{3,4,5}};
            double[][] result = LinearAlgebra.matrixAdd(matrix3x4, matrix3x3_invalid);
        });
    }
    @Test
    @Timeout(2)
    public void testInvalidMultiplicationBaseline()throws Exception{
        assertThrows(IllegalArgumentException.class,() -> {
            double[][] matrix3x3_invalid = {{1, 2,4}, {3, 4, 5}, {5, 6,6,7}};
            double[][] matrix3x3 = {{1, 2, 3}, {4, 5, 6},{3,4,5}};
            double[][] result = LinearAlgebra.multiplyMatrices(matrix3x3, matrix3x3_invalid);
        });
    }
    @Test
    @Timeout(2)
    public void testInvalidMultiplicationOptimized()throws Exception{
        assertThrows(IllegalArgumentException.class,() -> {
            double[][] matrix3x3_invalid = {{1, 2,4}, {3, 4, 5}, {5, 6,6,7}};
            double[][] matrix3x3 = {{1, 2, 3}, {4, 5, 6},{3,4,5}};
            double[][] result = LinearAlgebra.matSeriell_3(matrix3x3, matrix3x3_invalid);
        });
    }

    @Test
    @Timeout(2)
    public void testInvalidMultiplicationParallel()throws Exception{
        assertThrows(IllegalArgumentException.class,() -> {
            double[][] matrix3x3_invalid = {{1, 2,4}, {3, 4, 5}, {5, 6,6,7}};
            double[][] matrix3x3 = {{1, 2, 3}, {4, 5, 6},{3,4,5}};
            double[][] result = LinearAlgebra.matParallel_3(matrix3x3, matrix3x3_invalid,true);
        });
    }
    @Test
    @Timeout(2)
    public void testInvalidMatrixVectorMultiplication()throws Exception{
        assertThrows(IllegalArgumentException.class,() -> {
            double[][] matrix3x3_invalid = {{1, 2,4}, {3, 4, 5}, {5, 6,6,7}};
            double[] vector = {1, 2, 3};
            double[] result = LinearAlgebra.matrixMultVec(matrix3x3_invalid, vector);
        });
    }
    @Test
    @Timeout(2)
    public void testInvalidMatrixVectorMultiplicationDimensions()throws Exception{
        assertThrows(IllegalArgumentException.class,() -> {
            double[][] matrix3x2_invalid = {{1, 2,4}, {3, 4, 5}, {5, 6,7}};
            double[] vector = {1, 2, 3,4};
            double[] result = LinearAlgebra.matrixMultVec(matrix3x2_invalid, vector);
        });
    }


    @Test
    @Disabled
    public void testParallelMultiplication()throws Exception{
        int size = 4000;
        double[][] matrixA = LinearAlgebra.getRandomMatrix(size,size);
        double[][] matrixB = LinearAlgebra.getRandomMatrix(size,size);
        result =  LinearAlgebra.matParallel_3(matrixA,matrixB,true);
        assertNotNull(result);
    }

    @Test
    @Disabled
    public void testMeasureTimeQuick()throws Exception{
        LinearAlgebra.measureTime(new int[]{128,256,512,1024});
    }

    @Test
    @Disabled
    public void testMeasureTimeLong()throws Exception{
        LinearAlgebra.measureTime(new int[]{128,256,512,1024,2048,4096});
    }
}
