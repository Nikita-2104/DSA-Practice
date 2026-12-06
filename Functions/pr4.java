import java.util.*;
public class pr4 {
    public static int findProduct(int a, int b){
        int product = a * b;
        System.out.print("The product of " +a+ " and "+b+ " is :" +product);
        return product;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // Function Call
        findProduct(a, b);
    }
}
