package Practice;

public class MergingTwoArray {
    void mergeArray(int[] a,int[] b){
        int[] c=new int[a.length+b.length];
        int d=0;
        for(int i=0;i<a.length;i++){
            c[d]=a[i];
            d++;
        }
        for(int i=0;i<b.length;i++){
            c[d]=b[i];
            d++;
        }
        for(int i=0;i<c.length;i++){
            System.out.print(c[i]+" ");
        }
    }
    public static void main(String[] args) {
        MergingTwoArray m=new MergingTwoArray();
        int[] a={1,2,3};
        int[] b={4,5};
        m.mergeArray(a,b);
    }
}
