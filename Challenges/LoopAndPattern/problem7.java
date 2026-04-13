package LoopAndPattern;
import java.util.*;
public class problem7 {
    
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n;
        int count =0;
        System.out.println("Enter the value of n: ");
        n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n+1-i;j++){
                System.out.print(j+ " ");
                //  count++;
            }
            System.out.print("\n");
        }
    }
}

