package StringsAndPrinting;
public class printf {
    public static void main(StringDemo args[]){
        int A = -23;
        float B = 23.23f;
        char C = 'A';
        System.out.printf("Hello %d %f %c\n",A,B,C );
        System.out.printf("%o\n",A);// octet
        System.out.printf("%x\n",A); // hexadecimal
        System.out.printf("%5d\n",A); 
    }
}
