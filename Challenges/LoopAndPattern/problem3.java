package LoopAndPattern;
import java.util.*;
public class problem3 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("Enter the value of n: ");
        n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print((j+i)+ " ");

            }
            System.out.print("\n");
        }
    }
}
