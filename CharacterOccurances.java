package Practice;

public class CharacterOccurances {
    void occuranceOfChar(String a, char b) {
        String d=a.replaceAll(String.valueOf(b),"");
        int x=a.length();
        int y=d.length();
        int z=x-y;
        System.out.println(z);
    }
    public static void main(String[] args) {
        CharacterOccurances c=new CharacterOccurances();
        c.occuranceOfChar("Javacoding", 'a');
    }
}
