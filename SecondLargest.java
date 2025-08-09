package Practice;

public class SecondLargest {
    void secondLarge(int[] a){
        int large=a[0];
        int SecLarge=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]>large){
                large=a[i];
            }
        }
        for(int i=1;i<a.length;i++){
            if(a[i]>SecLarge && a[i]<large){
                SecLarge=a[i];
            }
        }
        System.out.println(SecLarge);
    }
    public static void main(String[] args) {
        SecondLargest s=new SecondLargest();
        int[] a={3,5,9,1,10,2};
        s.secondLarge(a);
    }
}
