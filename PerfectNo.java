package Practice;

public class PerfectNo {
    public static void main(String[] args) {
        int a=28;
        int b=0;
        for(int i=1;i<a;i++){
            if(a%i==0){
                b=b+i;
            }
        }
        if(b==a){
            System.out.println("Perfect Number");
        }else{
            System.out.println("Not a Perfect Number");
        }
    }
}
