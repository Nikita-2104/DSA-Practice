
import java.util.*;

public class pr1 {

    public static void findAvg(int a, int b, int c) {
        int avg = (a + b + c) / 3;
        System.out.println("Average of three numbers: " + avg);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = sc.nextInt();

        System.out.print("Enter b: ");
        int b = sc.nextInt();

        System.out.print("Enter c: ");
        int c = sc.nextInt();

        findAvg(a, b, c);
    }
}
