package homework;
/**
 * @author Ciobanu Andreea Simona
 */

public class Homework {
    static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        String type = args[1];

        long startTime = System.nanoTime();

        int[][] matrix = new int[n][n];

        if(type.equals("rectangle")) { rectangle(matrix);}
        else if(type.equals("circle")) { circle(matrix);}
        else { System.out.println("Oh, no! What shape is that??"); return; }

        long endTime = System.nanoTime();
        if(n < 1000) { System.out.println(stringMatrix(matrix));}
        else { System.out.println("Run time: " + (endTime-startTime) + " nanoseconds.");}
    }

    //Create the image of a dark rectangle, on a white background.
    public static void rectangle(int[][] matrix) {
        int n = matrix.length;
        //white background
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {matrix[i][j] = 255;}
        }
        //coordinates
        int start = n / 4;
        int end = 3 * n / 4;
        for (int i = start; i < end; i++) {
            for (int j = start; j < end; j++) { matrix[i][j] = 0;}
        }
    }
    //Create the image of a white circle, on a dark background.
    public static void circle(int[][] matrix) {
        int n = matrix.length;
        //black background
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {matrix[i][j] = 0;}
        }
        int center = n / 2;
        int radius = n / 4;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int dx = i - center;
                int dy = j - center;
                if (dx * dx + dy * dy <= radius * radius) { matrix[i][j] = 255; }
            }
        }
    }

    public static String stringMatrix(int[][] matrix) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j] == 255) { result.append(new String(Character.toChars(0x2B1C)));}
                else {result.append(new String(Character.toChars(0x2B1B))); }
                result.append(" ");
            }
            result.append("\n");
        }
        return result.toString();
    }
}