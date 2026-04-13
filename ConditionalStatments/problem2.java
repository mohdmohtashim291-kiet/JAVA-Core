import java.util.*;

public class problem2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the value of n : ");
        n= sc.nextInt();
        if(n>0){
            System.out.println("Positive");
        }
        else if(n==0){
            System.out.println("Given number is 0");
        }
        else{
            System.out.println("Negative");
        }

    }
}
