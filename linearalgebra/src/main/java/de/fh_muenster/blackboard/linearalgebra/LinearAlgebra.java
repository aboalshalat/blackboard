package de.fh_muenster.blackboard.linearalgebra;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class LinearAlgebra {
    static double delta = 5.E-10;
    public static boolean isMatrixInvalid(double[][] matrix){
        int rows = matrix.length, cols = matrix[0].length;
        for (int row = 0; row < rows; row++) {
            if (matrix[row].length != cols){
                return true;
            }
        }
        return false;
    }
    public static double[] addVectors(double[] a, double[] b) {
        if (a.length != b.length) {
            throw new IllegalArgumentException("Vector dimensions are different.");
        }
        int size = a.length;
        double[] c = new double[size];
        for (int i = 0; i < size; i++) {
            c[i] = a[i] + b[i];
        }
        return c;
    }

    public static double multiplyVectors(double[] a, double[] b) {
        if (a.length != b.length) {
            throw new IllegalArgumentException("Vector dimensions are different.");
        }
        int size = a.length;
        Double c = 0.0d;
        for (int i = 0; i < size; i++) {
            c += a[i] * b[i];
        }
        return c;
    }
    public static double[][] matrixAdd(double[][] a, double[][] b)throws IllegalArgumentException{
        if (a.length != b.length || a[0].length != b[0].length){
            throw new IllegalArgumentException("The Matrix dimensions are Different");
        }
        if (isMatrixInvalid(a) || isMatrixInvalid(b)){
            throw new IllegalArgumentException("matrix columns are not consistent");
        }
        int rowCount = a.length, colCount= a[0].length;
        double[][] c = new double[rowCount][colCount];
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                c[row][col] = a[row][col] + b[row][col];
            }
        }
        return c;
    }
    public static double[][] multiplyMatrices(double[][] matrixA, double[][] matrixB){
        if (matrixA[0].length != matrixB.length){
            throw new IllegalArgumentException("Matrices are not valid for multiplication.");
        }
        if (isMatrixInvalid(matrixA) || isMatrixInvalid(matrixB)){
            throw new IllegalArgumentException("Matrices cols have different lengths");
        }
        double[][] result = new double[matrixA.length][matrixB[0].length];
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixB[0].length; j++) {
                for (int k = 0; k < matrixB.length; k++) {
                    result[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }
        }
        return result;
    }
    public static double[][] transposeMatrix(double[][] matrixA){
        double[][] result = new double[matrixA[0].length][matrixA.length];
        for (int row = 0; row < matrixA[0].length; row++) {
            for (int col = 0; col < matrixA.length; col++) {
                result[row][col]=matrixA[col][row];
            }
        }
        return result;
    }

    public static double[][] matrixMultiplyParallel(double[][] a, double[][] b) {
        final Object lock = new Object();
        int amountThreadsStarted = 0;
        int matrixARowCount = a.length;
        int matrixAColCount = a[0].length;
        int matrixBRowCount = b.length;
        int matrixBColCount = b[0].length;

        if (matrixAColCount != matrixBRowCount) {
            throw new IllegalArgumentException("Matrices are not valid for multiplication.");
        }
        double[][] c = new double[matrixARowCount][matrixBColCount];
        double[][] d = transposeMatrix(b);
        // int count = 10;
        List<Thread> tasks = new ArrayList<Thread>();
        for (int i = 0; i < matrixARowCount; i++) {
            double[] ci = c[i];
            double[] ai = a[i];

            // task for every thread
            Runnable task = new Runnable() {
                public void run() {
                    for (int j = 0; j < matrixBColCount; j++) {
                        double[] dj = d[j];

                        ci[j] = multiplyVectors(ai, dj);
                    }
                }
            };

            Thread t = new Thread(task);
            tasks.add(t);
            amountThreadsStarted++;
            t.start();
        }
        for (Thread t : tasks) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return c;
    }

    public static double[] matrixMultVec(double[][] matrixA, double[] vecA){
        if (matrixA[0].length != vecA.length){
            throw new IllegalArgumentException("Matrix can't be multiplied with vecA");
        }
        if (isMatrixInvalid(matrixA)){
            throw new IllegalArgumentException("matrix columns are not consistent");
        }
        double[] resultVec= new double[matrixA.length];
        for (int row = 0; row < matrixA.length; row++) {
            for (int col = 0; col < vecA.length; col++) {
                resultVec[row] += matrixA[row][col] * vecA[col];
            }
        }
        return resultVec;
    }

    public static boolean areDoublesEqualWithDelta(double x, double y){
        return Math.abs(x-y)<=delta;
    }
    public static boolean areVectorsEqual(double[] vecA, double[] vecB){
        if (vecA.length != vecB.length){
            return false;
        }
        for (int row = 0; row < vecA.length; row++){
            if (!areDoublesEqualWithDelta(vecA[row], vecB[row])){
                return false;
            }
        }
        return true;
    }

    public static boolean assertMatrixEquals(double[][] matrixA, double[][] matrixB){
        if (isMatrixInvalid(matrixA) || isMatrixInvalid(matrixB)) {
            return false;
        }
        int rowCount = matrixA.length;
        for (int row = 0; row < rowCount; row++){
            if (!areVectorsEqual(matrixA[row],matrixB[row])){
                return false;
            }
        }
        return true;
    }
    public static double[][] createHilbertMatrix(int n) {
        double[][] hilbertMatrix = new double[n][n];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {

                hilbertMatrix[row][col] = (double) 1 / (row + col + 1);
            }
        }
        return hilbertMatrix;
    }
    private static int fak(int n){
        int result = 1;
        for (int i = n; i >0 ; i--) {
            result*=i;
        }
        return result;
    }
    private static int binominal(int n, int k){
        return fak(n)/(fak(k)*fak(n-k));
    }

    public static double[][] createHilbertInverse(int n){
        double[][] hilbertInverse = new double[n][n];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                hilbertInverse[i-1][j-1]= Math.pow(-1,i+j)*(i+j-1)
                        *binominal(n+i-1,n-j)
                        *binominal(n+j-1,n-i)
                        *Math.pow(binominal(i+j-2,i-1),2);
            }
        }
        return hilbertInverse;
    }

    public static double[][] matrixIdentity(int n){
        double[][] result = new double[n][n];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (row == col){
                    result[row][col] = 1;
                }
            }
        }
        return result;
    }
    public static double[][] getRandomMatrix(int rowCount, int colCount){
        double[][] result = new double[rowCount][colCount];
        if (rowCount < 1 || colCount < 1){
            throw new IllegalArgumentException("input for randomMatrix must be bigger 0");
        }else{
            Random random = new Random();
            for (int i = 0; i<rowCount; i++){
                for (int j = 0; j < colCount; j++) {
                    result[i][j] = Math.random();
                }
            }
        }
        return result;
    }
    public static double[] getRandomVec(int rowCount){
        double[] result = new double[rowCount];
        for (int i = 0; i < rowCount; i++) {
            result[i] = Math.random();
        }
        return result;
    }
    public static double[][] matSeriell_3(double[][] a, double[][] b) {
        int aRows = a.length;
        int bCols = b[0].length;

        if (aRows != bCols) {
            throw new IllegalArgumentException("Matrix dimensions are different.");
        }
        if (isMatrixInvalid(a) || isMatrixInvalid(b)){
            throw new IllegalArgumentException("matrix columns are not consistent");
        }

        double[][] c = new double[aRows][bCols];
        double[][] d = transposeMatrix(b);

        for (int row = 0; row < aRows; row++) {
            for (int col = 0; col < bCols; col++) {
                c[row][col] = multiplyVectors(a[row], d[col]);
            }
        }
        return c;
    }
    /*
    public static double[][] matParallel_3(double[][] a, double[][] b) {
        int aRows = a.length;
        int bCols = b[0].length;

        if (aRows != bCols) {
            throw new IllegalArgumentException("Matrix dimensions are different.");
        }
        List<Thread> threads = new ArrayList<>();
        Runnable task = new Runnable() {
            double result;
            @Override
            public void run() {

            }
        }

        double[][] c = new double[aRows][bCols];
        double[][] d = transposeMatrix(b);

        for (int row = 0; row < aRows; row++) {
            for (int col = 0; col < bCols; col++) {
                c[row][col] = multiplyVectors(a[row], d[col]);
            }
        }
        return c;
    }
    */


    /*
    public static double[][] multiplyMatricesParallel(double[][] a, double[][] b){
        int rowACount = a.length, colACount = a[0].length, rowBCount = b.length, colBCount = b[0].length;
        if (colACount != rowBCount){
            throw new IllegalArgumentException("The Matrix dimensions does not match for multiplication");
        }
        double[][] bTransposed = LinearAlgebra.transposeMatrix(b);
        final double[][] result = new double[rowACount][colBCount];
        Thread[] threads = new Thread[colACount];
        for (int i = 0; i < rowACount; i++) {
            final int currentRow = i;
            for (int j = 0; j < colBCount; j++) {
                final int currentCol = j;
                threads[i] = new Thread(() -> {
                    // Berechnung durchführen
                    double result =
                    // Ergebnis im Array speichern
                    synchronized () {
                        result[currentRow][currentCol] = result;
                    }
                });

            }
        }

    }yx
     */
    protected static double getAmdahlValue(double optimized, double parallelized) {
        int cores = Runtime.getRuntime().availableProcessors();
        double percent = 100;
        return ((cores*(optimized-parallelized)) / ((cores-1) * optimized) ) * percent;
    }


    public  static double[][] matParallel_3 (double[][] a, double[][] b, boolean parallel) {

        if (a[0].length != b.length){
            throw new IllegalArgumentException("Matrices are not valid for multiplication");
        }
        if (isMatrixInvalid(a)||isMatrixInvalid(b)){
            throw new IllegalArgumentException("matrix columns are not consistent");
        }

        int rowsA = a.length;
        int colsB = b[0].length;

        double[][] c = new double[rowsA][colsB];
        double[][] d = transposeMatrix(b);
        ExecutorService executorService;

        if (parallel){
            /*
            int cores = Runtime.getRuntime().availableProcessors();
            threadPoolExecutor =  Executors.newFixedThreadPool(cores);
            */
            executorService =  Executors.newCachedThreadPool();
        }
        else {
            executorService = Executors.newFixedThreadPool(1);
        }

        for (int i = 0; i < a.length; i++ ){
            final int iFinal = i;
            executorService.execute(
                    new Runnable() {
                        @Override
                        public void run() {
                            for (int j = 0; j < b[0].length; j++) {
                                c[iFinal][j] = multiplyVectors(a[iFinal], d[j]);
                            }
                        }
                    }
            );
        }
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(1, TimeUnit.MINUTES)) {
                throw new IllegalStateException("Task timed out");
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
        return c;
    }

    public  static double[][] matParallel_2 (double[][] a, double[][] b, boolean parallel) {
        if (a[0].length != b.length){
            throw new IllegalArgumentException("Matrices are not valid for multiplication");
        }
        if (isMatrixInvalid(a)||isMatrixInvalid(b)){
            throw new IllegalArgumentException("matrix columns are not consistent");
        }

        int rowsA = a.length;
        int colsB = b[0].length;

        double[][] c = new double[rowsA][colsB];
        ExecutorService executorService;

        if (parallel){

            int cores = Runtime.getRuntime().availableProcessors();
            executorService =  Executors.newFixedThreadPool(cores);

            //executorService =  Executors.newCachedThreadPool();
        }
        else {
            executorService = Executors.newFixedThreadPool(1);
        }

        for (int i = 0; i < a.length; i++ ){
            final int iFinal = i;
            for (int j = 0; j < b[0].length; j++) {
                final int jFinal = j;
                    executorService.execute(new Runnable() {
                    @Override
                    public void run() {
                        for (int k = 0; k < a[0].length; k++) {
                            c[iFinal][jFinal] += a[iFinal][k] * b[k][jFinal];
                        }
                    }
                });
            }
        }
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(1, TimeUnit.MINUTES)) {
                throw new IllegalStateException("Task timed out");
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
        return c;
    }
    public static void showTable(double[][] results){
        System.out.println(" dim |  baseline |    optimized     |  parallelized    | speedup | Amdahl");
        System.out.println("-----+-----------+-----------+------+-----------+------+---------+--------");
        System.out.println("  n  |   b[us]   |   o[us]   |  b/o |   p[us]   |  b/p |   o/p   | pi[%]");
        System.out.println("-----+-----------+-----------+------+-----------+------+---------+--------");
        for (int i = 0; i < results.length; i++) {
            System.out.format("%4.0f |%11.0f|%11.0f| %4.1f |%11.0f| %4.1f |  %5.1f  | %4.0f\n",results[i][0],results[i][1],results[i][2],results[i][3],results[i][4],results[i][5],results[i][6],results[i][7]);
        }
    }

    public static void measureTime(int[] dims){
        int dim;
        double[][] results = new double[dims.length][8];
        double[][] matrixA;
        double[][] matrixB;
        long startTime, endTime, timeDifference;
        int proc = Runtime.getRuntime().availableProcessors();
        System.out.println("processor count: "+proc);
        for (int i = 0; i < dims.length; i++) {
            dim = dims[i];
            matrixA = getRandomMatrix(dim,dim);
            matrixB = getRandomMatrix(dim,dim);
            // add the dim to the results
            results[i][0] = dim;

            //measure baseline
            startTime = System.nanoTime();
            multiplyMatrices(matrixA,matrixB);
            endTime = System.nanoTime();
            timeDifference = endTime - startTime;
            results[i][1] = timeDifference;

            //measure optimized
            startTime = System.nanoTime();
            matParallel_3(matrixA,matrixB,false);
            endTime = System.nanoTime();
            timeDifference = endTime - startTime;
            results[i][2] = timeDifference;

            //measure parallelized
            startTime = System.nanoTime();
            matParallel_3(matrixA,matrixB,true);
            endTime = System.nanoTime();
            timeDifference = endTime - startTime;
            results[i][4] = timeDifference;

            results[i][5] = results[i][1]/results[i][4];
            //speedup
            results[i][6] = results[i][2] / results[i][4];
            //b/0
            results[i][3] = results[i][1] / results[i][2];

            //am
            //double amdahl = (proc - (proc * results[i][6])) / (results[i][6] * (-proc + 1));
            results[i][7] = getAmdahlValue(results[i][2],results[i][4]);
            //results[i][7] = amdahl;

        }
        showTable(results);
    }
}
