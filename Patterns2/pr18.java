// Butterfly Pattern
public class pr18 {
    public static void main(String[]args){
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = i; j <= n-1; j++){
                System.out.print(" ");
            }
            for (int j = i; j <= n-1; j++){
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
    }
    


    // Lower Half of the Pattern
    for (int i = n; i >= 1; i--) {
        
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = i; j <= n-1; j++){
                System.out.print(" ");
            }
            for (int j = i; j <= n-1; j++){
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
    }
}
}