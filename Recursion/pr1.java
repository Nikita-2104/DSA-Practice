// To print Number 5 to 1
import java.util.*;
public class pr1 {
    public static void num5to1(int n){
        if(n == 0){
            return;
        }
        System.out.print(n);
        num5to1(n-1);
    }
    public static void main(String[] args){
        int n = 5;
        num5to1(n);
    }
}
