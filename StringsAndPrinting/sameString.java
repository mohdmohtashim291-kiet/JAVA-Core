package StringsAndPrinting;

public class sameString {
    public static void main(String[] args){
        String str1 = "Java";
        String str3 = "Java";// memory are in pool
        String str2 = new String("Java"); // memory are in heap 
        System.out.println(str1==str2);
        System.out.println(str1==str3);

    }
}
