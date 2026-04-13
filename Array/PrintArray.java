package Array;
import java.util.*;
public class PrintArray {
    public static void main(String[] args){
        // very array in java create in heap;
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("Enter the value of n:");
        n = sc.nextInt();
        int A[] = new int[n];
        // this known as how to insilazed 
        // int A[] = {1,3,5,6,7};
        // System.out.print(A.length);
        for(int i=0;i<n;i++){
        System.out.print(A[i]);
        }
        // if print element in reverse order 
          for(int i=n-1;i>=0;i--){
        System.out.print(A[i]);
        }
        //for printing all the element in an array;
        for(int i:A){
            System.out.println(i);
        }
    }
}
