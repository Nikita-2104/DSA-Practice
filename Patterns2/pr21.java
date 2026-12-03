// Palindromic Numeric Pattern
public class pr21 {
      public static void main(String[] args){
            int n = 5;
        
            for(int i = 1; i <= n; i++){
                // Spaces
                for(int j = 1; j <= n-i; j++){
                    System.out.print(" ");
                }
                // 1st half of the pattern
                for(int j = i; j >= 1; j--){
                    System.out.print(j);
                }
                // 
                for(int j = 2; j <= i; j++){
                    System.out.print(j);
                }
                System.out.println();
            }
      }
}