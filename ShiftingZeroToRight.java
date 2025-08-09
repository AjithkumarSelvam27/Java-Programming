package Practice;

public class ShiftingZeroToRight {
    public static void main(String[] args) {
        int[] a={0,0,4,2,4,0,6,4,0};
        int[] b=new int[a.length];
        int c=0;
        for(int i=0;i<a.length;i++){
                if(a[i]!=0){
                  b[c]=a[i];
                  c++;
                }
        }


       /* for(int i=c;i<a.length;i++){
            b[c]=0;
        }
       */
        for(int i=0;i<b.length;i++){
            System.out.print(b[i]+" ");
        }
    }
}
