package Practice;

public class NoDegits {
    public static void main(String[] args) {
        int a=1234322;
        int count=0;
        while(a>0){
            //int b=a%10;
            count++;
            a=a/10;
        }
        System.out.println(count);
    }
}
