public class Task3_TwoDimensional {
    public static void main(String[] args) {

        int[][] matrix = new int[10][10];
        int sum = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == j) {
                    matrix[i][j] = i;
                    sum += i;
                } else {
                    matrix[i][j] = 0;
                }
            }

        }
        System.out.println("Matrix:");
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Sum of diagonal elements: " + sum);
    }
    }
