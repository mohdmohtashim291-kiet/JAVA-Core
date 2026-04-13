// package ConditionalStatments.java;
import java.util.Scanner;

public class problem1 {
    public static void main(String[] args){
    
        Scanner sc = new Scanner(System.in);
        int x , y , z;
        System.out.println("Enter the value of x : ");
        x = sc.nextInt();
        System.out.println("Enter the value of y : ");
        y = sc.nextInt();
        System.out.println("Enter the value of z : ");
        z = sc.nextInt();
        // class - function -> kamm  - object -
        if(x>y && x>z){
             System.out.println("x is greatest " +x);
        
        }
        else if(y>x && y>z ){
            System.out.println(y+" y is greatest " );
        }
        else{
            System.out.println("z is greatest " +z);
        }
    }
}
