import java.util.*;

public class Arithmetic {
    public static void main(String args[]){
         int a ,b;
        Scanner x=new Scanner(System.in);
        // int a;
        System.out.println("Enter the value of a");
        a = x.nextInt();
        System.out.println("Enter the value of b");
        b = x.nextInt();
        System.out.println("Sum is " +(a+b));
        System.out.println("Subtraction is "+(a-b));
        System.out.println("Multipication is "+(a*b));
        System.out.println("Division is "+(a/b));
        System.out.println("Remainder is "+(a%b));
    }
}
