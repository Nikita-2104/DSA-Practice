// To print Number 1 to 5
import java.util.*;
public class pr2 {
    public static void num5to1(int n){
        if(n == 6){
            return;
        }
        System.out.print(n);
        num5to1(n+1);
    }
    public static void main(String[] args){
        int n = 1;
        num5to1(n);
    }
}
