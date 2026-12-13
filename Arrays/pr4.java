// PRACTICE ARRAYS

// CODE TO PRINT SUM AND AVERAGE OF ARRAY
// import java.util.*;
// public class pr4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {20, 45, 40, 30, 10};
//         int sum = 0;
//         for(int num : arr){
//             sum += num;
//         }
//         double avg = (double) sum / arr.length;
//         System.out.println("The Sum of Array is : " + sum);
//         System.out.println("The Average of Array is : " + avg);
//     }
// }


// Code to Reverse an array
// import java.util.*;
// public class pr4 {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {10, 20, 30, 40, 50};
//         System.out.println("Original Array:");
//         for(int num : arr){
//             System.out.print(num + " ");
//         }
//         System.out.println();
//         int left = 0;
//         int right = arr.length - 1;
//         while(left < right){
//             int temp = arr[left];
//             arr[left] = arr[right];
//             arr[right] = temp;
//             left++;
//             right--;
//         }
//         System.out.println("Reversed Array:");
//         for(int num : arr){
//             System.out.print(num + " ");
//         }
//     }
// }


// Count Odd and Even numbers
import java.util.*;
public class pr4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {10, 33, 45, 67, 32};
        int oddCount = 0;
        int evenCount = 0;
        for(int num : arr){
            if(num % 2 == 0){
                evenCount++;
            } 
            else {
                oddCount++;
            }
        }
        System.out.println("Count of Even numbers: " + evenCount);
        System.out.println("Count of Odd numbers: " + oddCount);
    }
}