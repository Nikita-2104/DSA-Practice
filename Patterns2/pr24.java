public class pr24 {
    public static void main(String[] args) {
        int n = 5;

        // Upper Part
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = i; j <= n; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Lower Part
        for (int i = n-1; i >= 1; i--) {

            // Spaces
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = i; j <= n; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
