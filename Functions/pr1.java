// Code To Print your name using function
import java.util.*;
public class pr1 {
    public static void printMyname(String name) {
        System.out.print(name);
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        // Function Call
        printMyname(name);
    }
}
