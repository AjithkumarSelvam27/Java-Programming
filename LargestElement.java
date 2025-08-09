package Practice;

public class LargestElement {
    void largeElement(int[] a){
        int large=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]>large){
                large=a[i];
            }
        }
        System.out.println(large);
    }
    public static void main(String[] args) {
        LargestElement l=new LargestElement();
        int[] a={3,5,9,1,10,2};
        l.largeElement(a);

    }
}
