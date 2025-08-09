package Practice;

public class Fibonacci {
    void series(int a){
        int b=0;int c=1;
        int d=0;
        for(int i=0;i<a;i++){
            System.out.print(d+" ");
           d=b+c;
           c=b;
           b=d;
        }
    }
    public static void main(String[] args) {
        Fibonacci f=new Fibonacci();
        int a=10;
        f.series(a);
    }
}
