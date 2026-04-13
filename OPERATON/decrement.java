import java.util.*;;
 class decrement {
    public static void main(String args[]){
        int x , y;
        Scanner sc=new Scanner(System.in);
        System.out.println("TEll teh value of x : ");
        x = sc.nextInt();
        y = --x;//pre-decrement phele x ki value decrease hui phir y me gayi
        System.out.println("Y is " +y);
        System.out.println("x is " +x);
         y = x--;//post-decrement pele x ki value x ki value y ki gayi phir decrease hui
        System.out.println("Y is " +y);
        System.out.println("x is " +x);
    }
}
