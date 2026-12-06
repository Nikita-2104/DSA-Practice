import java.util.*;
public class pr7 {
    public static void Printtable(int n){
        for (int i = 1; i <= 10; i++){
             System.out.println(n  + " X " + i + " = " + n * i); 
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // Function call
        Printtable(n);
    }
}
