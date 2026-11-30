import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemoveDuplicateCharacters {
    
    public static void main(String[] args) {
        
        String str;
        try (Scanner scn = new Scanner(System.in)) {
            str = scn.hasNextLine() ? scn.nextLine() : "";
        }

        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for(int i = 0;i<str.length();i++){
            set.add(str.charAt(i));
        }

        for(char ch : set)
            System.out.print(ch);
    }
}
