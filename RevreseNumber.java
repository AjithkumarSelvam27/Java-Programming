package Practice;

public class RevreseNumber {
    public static void main(String[] args) {
        int a=123;
        while (a>0){
            int b=a%10;
            System.out.print(b);
            a=a/10;
        }
    }
}
