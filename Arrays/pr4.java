import java.util.*;
public class pr4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {20, 45, 40, 30, 10};
        int sum = 0;

        for(int num : arr){
            sum += num;
        }
         double avg = (double) sum / arr.length;
          System.out.println("The Sum of Array is : " + sum);
           System.out.println("The Average of Array is : " + avg);
    }
}
