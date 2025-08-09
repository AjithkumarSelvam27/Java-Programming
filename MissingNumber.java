package Practice;

public class MissingNumber {
    void missedNumber(int[] a){
        int b=0;
        int c=0;
        for(int i=0;i<a.length;i++){
            b=b+a[i];
        }
      for(int i=1;i<=a.length+1;i++){
          c=c+i;
      }
      int d=c-b;
      System.out.println("Missing Number is: "+ d);
    }
    public static void main(String[] args) {
        MissingNumber m=new MissingNumber();
        int[] a={1,2,4,5};
        m.missedNumber(a);
    }
}
