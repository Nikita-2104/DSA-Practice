// import java.util.*;
// public class pr10 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         int rows = sc.nextInt();
//         int cols = sc.nextInt();
//         int[][] arr = new int[rows][cols];
//         // input
//         for (int i = 0; i < rows; i++){
//             for (int j = 0; j < cols; j++){
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         // output
//         for (int i = 0; i < rows; i++){
//             for (int j = 0; j < cols; j++){
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }

// Search for X
import java.util.*;
public class pr10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        // input
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int x = sc.nextInt();
        // output
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                if (arr[i][j] == x){
                    System.out.println("Found at: " + i + ", " + j);
                }
            }
        }
    }
}
