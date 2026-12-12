import java.util.*;
public class pr3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int size = sc.nextInt();

        int numbers[] = new int[size];

        // Input
        for(int i = 0; i < size; i++) {
            numbers[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        // Find maximum and minimum
        for(int i = 0; i < numbers.length; i++) {

            if(numbers[i] < min) {
                min = numbers[i];
            }

            if(numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Maximum number: " + max);
        System.out.println("Minimum number: " + min);
    }
}
