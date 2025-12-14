public class MatrixOperations {
    public static int[][] addMatrices(int[][] matrixA, int[][] matrixB) {
        if (matrixA == null || matrixB == null) {
            throw new IllegalArgumentException("Matrices cannot be null");
        }

        if (matrixA.length == 0 || matrixB.length == 0) {
            throw new IllegalArgumentException("Matrices cannot be empty");
        }

        int rows = matrixA.length;
        int cols = matrixA[0].length;

        if (rows != matrixB.length || cols != matrixB[0].length) {
            throw new IllegalArgumentException(
                "Matrices must have the same dimensions for addition");
        }

        for (int i = 0; i < rows; i++) {
            if (matrixA[i].length != cols || matrixB[i].length != cols) {
                throw new IllegalArgumentException("Invalid matrix: rows have different lengths");
            }
        }

        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

        return result;
    }

    public static int calculateSumLargestEvenColumns(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Matrix cannot be null or empty");
        }

        int sum = 0;
        int cols = matrix[0].length;

        for (int col = 0; col < cols; col += 2) {
            int maxInColumn = matrix[0][col];

            for (int row = 1; row < matrix.length; row++) {
                if (matrix[row][col] > maxInColumn) {
                    maxInColumn = matrix[row][col];
                }
            }

            sum += maxInColumn;
        }

        return sum;
    }

    public static int calculateSumSmallestOddColumns(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Matrix cannot be null or empty");
        }

        int sum = 0;
        int cols = matrix[0].length;

        for (int col = 1; col < cols; col += 2) {
            int minInColumn = matrix[0][col];

            for (int row = 1; row < matrix.length; row++) {
                if (matrix[row][col] < minInColumn) {
                    minInColumn = matrix[row][col];
                }
            }

            sum += minInColumn;
        }

        return sum;
    }

    public static void printMatrix(int[][] matrix) {
        if (matrix == null) {
            System.out.println("null");
            return;
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
