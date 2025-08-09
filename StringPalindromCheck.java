package Practice;

public class StringPalindromCheck {

    void palindromeCheck(String a){
        String b=a;
        String c="";
        for(int i=a.length()-1;i>=0;i--){
            c=c+a.charAt(i);
        }
        if(b.equals(c)){
            System.out.println("It is a Palindrome");
        }else{
            System.out.println("It is not Palindrome");
        }
    }
    public static void main(String[] args) {
        StringPalindromCheck p=new StringPalindromCheck();
        p.palindromeCheck("assfa");
    }
}
