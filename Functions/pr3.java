import java.util.*;
public class pr3 {
    public static int findFactorial(int n){
        int factorial = 1;
        for(int i = 1; i <= n; i++){
            factorial *= i;
        }
        System.out.println(factorial);
        return factorial;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Function call
        findFactorial(n);
    }
}
