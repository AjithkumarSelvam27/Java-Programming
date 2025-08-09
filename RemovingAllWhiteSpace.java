package Practice;

public class RemovingAllWhiteSpace {
    void RemoveSpace(String a){
       String b=a.replaceAll("\\s","");
       System.out.println(b);
    }
    public static void main(String[] args) {
        RemovingAllWhiteSpace r=new RemovingAllWhiteSpace();
        r.RemoveSpace("Java Coding Skill");
    }
}
