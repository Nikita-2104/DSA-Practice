import java.util.*;
public class pr2 {
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter name:");
    String fullname = sc.nextLine();
    System.out.print(fullname);
    System.out.println(fullname.length());
    for (int i = 0; i < fullname.length(); i++){
        System.out.println(fullname.charAt(i));
   }
 }
}
