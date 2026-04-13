package Basic;
import java.util.*;
public class QuadraticEquation {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a , b, c;
        double x,y,z;
        System.out.println("Tell the value");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        z = Math.sqrt((b*b)-(4*a*c));
        x = (-b+z)/(2*a);
        y = (-b-z)/(2*a);
        System.out.println("Roots are "+x +y);

    }
}
