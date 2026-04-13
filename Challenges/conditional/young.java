package conditional;
import java.util.*;
public class young {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int age;
    System.out.println("Enter the age");
    age = sc.nextInt();
    if(age>=18){
        System.out.println("Young");
    }
    else{
        System.out.println("Not young");
    }
    }
}
