public class Main {

    public static void main(String[] args) {
        try {
            int[][] matrixA = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
            };

            int[][] matrixB = {
                {2, 3, 4, 5},
                {1, 2, 3, 4},
                {5, 6, 7, 8}
            };

            System.out.println("Matrix A:");
            MatrixOperations.printMatrix(matrixA);

            System.out.println("\nMatrix B:");
            MatrixOperations.printMatrix(matrixB);

            int[][] matrixC = MatrixOperations.addMatrices(matrixA, matrixB);

            System.out.println("\nMatrix C = A + B:");
            MatrixOperations.printMatrix(matrixC);

            int sumLargestEvenColumns =
                MatrixOperations.calculateSumLargestEvenColumns(matrixC);

            int sumSmallestOddColumns =
                MatrixOperations.calculateSumSmallestOddColumns(matrixC);

            System.out.println("\nResults:");
            System.out.println("Sum of largest elements in even-numbered columns: "
                + sumLargestEvenColumns);
            System.out.println("Sum of smallest elements in odd-numbered columns: "
                + sumSmallestOddColumns);

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("Error: Null pointer encountered - " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}