import java.util.*;
public class pr6 {
    public static int findOddEven(int n){
        if(n % 2 == 0){
                System.out.println("The number " +n+ " is an even number");
            }
        else{
            System.out.println("The number " +n+ " is an odd number");
        }
        return 0;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");3
        int n = sc.nextInt();

        // Function call
        findOddEven(n);
    }
}

