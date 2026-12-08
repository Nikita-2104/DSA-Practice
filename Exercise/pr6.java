public class pr6 {
    public static void inFiniteLoop() {
        do {
            System.out.println("This is an infinite loop");
        } 
        while (true);
    }
    public static void main(String[] args) {
        inFiniteLoop();
    }
}
