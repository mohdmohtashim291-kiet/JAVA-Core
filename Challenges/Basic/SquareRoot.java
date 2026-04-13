package Basic;
import java.util.*;

public class SquareRoot {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        double area,s;
        int a,b,c;
        System.out.println("tell the side : ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        s=(a+b+c)/2;
        area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println(area);
    }
}
