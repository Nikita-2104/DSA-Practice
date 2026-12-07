import java.util.*;
public class pr8 {
    public static int findAvgofThreeNo(int a, int b, int c){
        int avg = (a + b + c) / 3;
        System.out.print("The Average of Three numbers is " + avg);
        return avg;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // Function Call
        findAvgofThreeNo(a, b, c);
    }
}
