package Practice;

public class FirstNonRepeatChar {
    void repeatedChar(String a){

        for(int i=0;i<a.length();i++){
            boolean Notunique=false;
            for(int j=1+i;j<a.length();j++){
                if(a.charAt(i)==a.charAt(j)){
                    Notunique=true;
                }
            }
            if(Notunique==false){
                System.out.println(a.charAt(i));
                break;
            }
        }
    }
    public static void main(String[] args) {
        FirstNonRepeatChar f=new FirstNonRepeatChar();
        f.repeatedChar("swiss");
    }

}
