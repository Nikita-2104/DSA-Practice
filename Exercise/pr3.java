import java.util.*;
public class pr3 {
    public static int findGreaterNo(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a : ");
        int a = sc.nextInt();

        System.out.print("Enter b : ");
        int b = sc.nextInt();

        int greater = findGreaterNo(a, b);
        System.out.println("Greater Number is: " + greater);
    }
}
