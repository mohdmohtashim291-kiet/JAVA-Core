package loop;
import java.util.*;
public class ForLoop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the value of n : ");
        n= sc.nextInt();
        System.out.println("Natural number till n is " +n);
        for(int i=1;i<=n;i++){
            System.out.println(i);
        }
    }
}
