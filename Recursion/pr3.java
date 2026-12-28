// To print N natural numbers
import java.util.*;
public class pr3 {
    public static void naturalnum(int i, int n,int sum){
        if(i == n){
            sum += i;
            System.out.print(sum);
            return;
        }
        sum += i;
        naturalnum(i+1, n, sum);
    }
    public static void main(String[] args){
        naturalnum(1, 5, 0);
    }
}
