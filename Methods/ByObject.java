package Methods;
import java.util.*;
public class ByObject {
    int max(int x , int y){
    if (x>y) {
        return x;
    }
    else{
        return y;
    }
   }
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value : ");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c;
    ByObject mp = new ByObject();
    c = mp.max(a, b);
    System.out.println("The maximum a and b ");
    System.out.print(c);
   }
}
