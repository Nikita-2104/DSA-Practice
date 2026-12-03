// Diamond Pattern
public class pr23 {
    public static void main(String[] args) {
        int n = 5;

        // Upper Part
        for (int i = 1; i <= n; i++) {
            // Spaces
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print(j);
            }

            System.out.println();
        }

        // Lower Part
        for (int i = n-1; i >= 1; i--) {
            // Spaces
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}




// concentric square number pattern
// X star Pattern
// Hourglass Pattern
