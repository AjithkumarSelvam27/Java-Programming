package Practice;

public class CommonElementInTwoArray {
    void commonElement(int[] a, int[] b){
        for(int i=0;i<a.length;i++){
            boolean notUnique=false;
            for(int j=0;j<b.length;j++){
                if(a[i]==b[j]){
                    notUnique=true;
                }
            }
            if(notUnique==true){
                System.out.print(a[i]+" ");
            }
        }
    }
    public static void main(String[] args) {
        CommonElementInTwoArray c=new CommonElementInTwoArray();
        int[] a={1,2,3,4};
        int[] b={3,5};
        c.commonElement(a,b);
    }
}
