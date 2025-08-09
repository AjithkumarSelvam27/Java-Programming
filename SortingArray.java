package Practice;

public class    SortingArray {
    void sorting(int[] a){
        int b=0;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[j]<a[i]){
                    b=a[i];
                    a[i]=a[j];
                    a[j]=b;
                }
            }
        }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
    public static void main(String[] args) {
        SortingArray s=new SortingArray();
        int[] a={3,5,1,7,2};
        s.sorting(a);
    }
}
