package StringsAndPrinting;

public class StringDemo {
    public static void main(String[] args){
    String str1 ="Java ";
    String str2 = new String("Java Programme");
    char c[] = {'a','b','c','d'};
    String str3 = new String(c , 1 , 2); // start from count means how many letter need
    byte b[] = {66,67,68,69};
    String str4 = new String(b ,1 , 3);
    System.out.println(str4);
    System.out.println(str3);
    System.out.println(str1);
    System.out.println(str2);
        
    }
}
