package Practice;

public class Pattern1 {
    public static void main(String[] args) {
        int a=5;
        for(int i=0;i<a;i++){
            int b=1;
            for(int j=0;j<=i;j++){
                System.out.print(b+" ");
                b++;
            }
            System.out.println();
        }
    }
}
