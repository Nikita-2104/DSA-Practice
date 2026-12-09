public class pr8 {
    public static void findPower(int x, int n){
        int result = 1;
        for(int i = 1; i <= n; i++){
            result *= x;
        }
        System.out.println(x + " raised to the power " + n + " is: " + result);
    }
    public static void main(String[] args) {
        int x = 2;
        int n = 3;
        findPower(x, n);
    }
}
