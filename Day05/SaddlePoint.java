public class SaddlePoint {
    public static void findSaddlePoint(int[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {

            int min = matrix[i][0];
            int colIndex = 0;
            // Find minimum in current row
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    colIndex = j;
                }
            }
            boolean isMax = true;

            // Check maximum in that column
            for (int k = 0; k < rows; k++) {

                if (matrix[k][colIndex] > min) {
                    isMax = false;
                    break;
                }
            }
            // Both conditions satisfied
            if (isMax) {
                System.out.println("Saddle Point: " + min
                        + " at (Row " + (i + 1)
                        + ", Col " + (colIndex + 1) + ")");
                return;
            }
        }
        System.out.println("No Saddle Point Found");
    }
    public static void main(String[] args) {

        int[][] matrix = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        findSaddlePoint(matrix);
    }
}