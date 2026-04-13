import java.util.*;;
public class increment {
    public static void main(String args[]){
        int x , y;
        Scanner sc=new Scanner(System.in);
        System.out.println("TEll teh value of x : ");
        x = sc.nextInt();
        y = ++x;//pre-increment phele x ki value increease hui phir y me gayi
        System.out.println("Y is " +y);
        System.out.println("x is " +x);
         y = x++;//post-increment pele x ki value x ki value y ki gayi phir increase hui
        System.out.println("Y is " +y);
        System.out.println("x is " +x);
    }
}
