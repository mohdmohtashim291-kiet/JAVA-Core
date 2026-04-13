package Basic;
import java.util.*;
public class AreaOrVolume {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        float area,volume;
        System.out.println("TEll the side : ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        area = 2*((a*b)+(b*c)+(c*a));
        volume = a*b*c;
        System.out.println("Area"+area);
        System.out.println("Volume"+volume);

    }
}
