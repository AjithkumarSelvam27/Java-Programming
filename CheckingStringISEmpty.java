package Practice;

public class CheckingStringISEmpty {

    void IsEmpty(String a){
     if(a.isEmpty()){
         System.out.println("String is Empty");
     }else{
         System.out.println("String is not an Empty");
     }
    }
    public static void main(String[] args) {
        CheckingStringISEmpty c=new CheckingStringISEmpty();
        c.IsEmpty(" ");
    }
}
