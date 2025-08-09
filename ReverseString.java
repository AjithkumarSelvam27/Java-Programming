package Practice;

public class ReverseString {

    void ReverseSinglrWord(String a){
        String b=" ";
        for(int i=a.length()-1;i>=0;i--){
            b=b+a.charAt(i);
        }
        System.out.print(b);
    }

    void ReverseMultipleWord(String c){
        String[] a=c.split(" ");
        String d=" ";
        for(int i=a.length-1;i>=0;i--){
            //d=d+a[i];
            System.out.print(a[i]+" ");
        }

    }
    public static void main(String[] args) {
        ReverseString r=new ReverseString();
        r.ReverseSinglrWord("Java");
        r.ReverseMultipleWord("Java Code");
    }
}
