package Basic;
import java.util.*;
public class AreaOfTriagle {
    public static void main(String args[]){
        float b,h,area;
        Scanner sc=new Scanner(System.in);
        System.out.print("Base : ");
        b=sc.nextFloat();
        System.out.print("Height : ");
        h=sc.nextFloat();
        area = (b*h)/2;
        System.out.println("Area of Triangle is : "+area);
    }
}
