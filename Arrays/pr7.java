import java.util.*;
public class pr7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1, 0, 5, 4, 0};
        int index = 0;
        for (int num : arr){
            if(num != 0){
                arr[index] = num;
                index++;
            }
        }
        while (index < arr.length){
            arr[index] = 0;
            index ++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
