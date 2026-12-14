public class pr8 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7};
        boolean sorted = true;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            }
        }
        if(sorted = true){
            System.out.print("The Array is sorted.");
        }
        else{
            System.out.print("The Array is unsorted.");
        }
    }
}