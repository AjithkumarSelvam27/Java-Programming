package Practice;

public class AmstrongNo {
    public static void main(String[] args) {
        int a=153;
        int d=a;
        int b=0;
        int c=0;
        while(a>0){
         b=a%10;
         c=b*b*b+c;
         a=a/10;
        }
        if(d==c){
            System.out.println("Amstrong Number");
        }else{
            System.out.println("Not an Amstrong Number");
        }
    }
}
