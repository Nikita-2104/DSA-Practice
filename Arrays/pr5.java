// Linear search example
import java.util.*;
public class pr5 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {21, 45, 60};
        int index = -1;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 45){
                index = i;
                break;
            }
        }
        System.out.println("Index of 45: " + index);
    }
}
