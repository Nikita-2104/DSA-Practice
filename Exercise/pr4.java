import java.util.*;
public class pr4 {
    public static double circumference(double r) {
        return 2 * 3.14 * r;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double result = circumference(r);
        System.out.println("Circumference of circle is: " + result);
    }
}
