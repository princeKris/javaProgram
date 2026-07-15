// Topic: Two-dimensional array
// Definition: A 2D array stores data in rows and columns.
// Explanation: Nested loops are used to read rows and columns.

public class P03_TwoDimensionalArray {
    public static void main(String[] args) {
        int[][] matrix = {{1, 2}, {3, 4}}; // Creates 2x2 matrix.

        for (int row = 0; row < 2; row++) { // Loops rows.
            for (int col = 0; col < 2; col++) { // Loops columns.
                System.out.print(matrix[row][col] + " "); // Prints value.
            }
            System.out.println(); // Moves to next row.
        }
    }
}

