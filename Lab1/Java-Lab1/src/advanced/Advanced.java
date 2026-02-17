/**
 * @author Ciobanu Andreea Simona
 */
package advanced;
import static homework.Homework.circle;
import static homework.Homework.rectangle;

public class Advanced {
     static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        String type = args[1];

        int[][] matrix = new int[n][n];

        if(type.equals("rectangle")) { rectangle(matrix);}
        else if(type.equals("circle")) { circle(matrix);}
        else { System.out.println("Oh, no! What shape is that??"); return; }

        boundingBox(matrix);
    }
    public static void boundingBox(int[][] matrix) {
        int n = matrix.length;

        int top = n;
        int bottom = -1;
        int left = n;
        int right = -1;

        for(int i = 0; i<n; i++) {
            for(int j = 0; j < n; j++) {
                if(matrix[i][j] == 255) {
                    if(i < top) top = i;
                    if(i > bottom) bottom = i;
                    if(j < left) left = j;
                    if(j > right) right = j;
                }
            }
        }
        System.out.println("Box:");
        System.out.println("Top: " + top);
        System.out.println("Bottom: " + bottom);
        System.out.println("Left: " + left);
        System.out.println("Right: " + right);
    }
}