package Practice;

public class LeapYear {
    public static void main(String[] args) {
        int a=2021;
        if(a%400==0 || a%4==0 && a/100 !=0){
            System.out.println("Leap Year");
        }else{
            System.out.println("Not a leap year");
        }
    }
}
