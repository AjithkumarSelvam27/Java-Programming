package Practice;

public class RemovingDuplicate {
    void removeDuplicate(int[] a){
        for(int i=0;i<a.length;i++){
            boolean duplicate=false;
            for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j]){
                    duplicate=true;
                }
            }
            if(duplicate==false){
                System.out.print(a[i]+" ");
            }
        }
    }
    public static void main(String[] args) {
        RemovingDuplicate r=new RemovingDuplicate();
        int[] a={4,6,2,7,4,2,5};
        r.removeDuplicate(a);
    }
}
