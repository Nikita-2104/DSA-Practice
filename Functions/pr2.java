// Code to add two numbers using function
import java.util.*;
public class pr2{
    public static void addTwonumbers(int a, int b){
        int sum = a + b;
        System.out.print(sum);
        return;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // Function Call
        addTwonumbers(a, b);
    }
}