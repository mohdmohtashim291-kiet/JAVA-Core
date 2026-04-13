package string;
public class StringIndex {
    public static void main(String[] args){
        String str = "programmar@gamil.com";
        int z = str.indexOf('@');
        String username= str.substring(0,10);
        String mail= str.substring(11,16);
        String comp= "gmail";
        int x = mail.compareTo(comp);
        System.out.println(z);
        System.out.println(username);
        System.out.println(mail);
        System.out.println(x);
    }

}
