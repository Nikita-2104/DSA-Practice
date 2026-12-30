public class pr4{
    public static int Calculatefact(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        return n * Calculatefact(n-1);
    }
    public static void main(String[] args){
        int fact = Calculatefact(5); 
        System.out.print("Factorial of 5 is : " + fact);
    }
}