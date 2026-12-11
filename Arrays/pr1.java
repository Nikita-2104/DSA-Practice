import java.util.*;
public class pr1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int nums[] = new int[size];
        
        // input
        for(int i = 0; i < size; i++){
            nums[i] = sc.nextInt();
        }

        System.out.print("Enter the number to search : ");
        int x = sc.nextInt();

        // Output
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == x){
                System.out.print("X is Found at index : " + i);
            }
        }
    }
}
