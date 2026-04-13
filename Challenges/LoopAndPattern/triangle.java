package LoopAndPattern;
import java.util.*;
public class triangle {
    
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n;
        int count =0;
        System.out.println("Enter the value of n: ");
        n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j+i>=n+1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
                for(int k=2;k<=i;k++){
                    System.out.print("*");
                }

            }
            System.out.print("\n");
        }
    }
}

