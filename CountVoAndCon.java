package Practice;

public class CountVoAndCon {
    void count(String a){
        String b=a.toLowerCase();
        int vowels=0;
        int cons=0;
        for(int i=0;i<a.length();i++){
            char c=b.charAt(i);
            if(c=='a'||c=='e'||c=='o'||c=='u'||c=='i'){
                vowels++;
            }else{
                cons++;
            }
        }
        System.out.println("Vowels "+ vowels);
        System.out.println("Cons "+cons);
    }
    public static void main(String[] args) {
        CountVoAndCon c=new CountVoAndCon();
        c.count("Ajithkumar");
    }

}
