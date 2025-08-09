package Practice;

import java.util.Arrays;
import java.util.StringJoiner;

public class Anagram {
    public static void main(String[] args) {
        String a="listenn";
        String b="silent";
        char[] c=a.toCharArray();
        char[] d=b.toCharArray();
        Arrays.sort(c);
        Arrays.sort(d);
        if(Arrays.equals(c,d)){
            System.out.println("Anagram");
        }else{
            System.out.println("Not an Anagram");
        }
    }
}
