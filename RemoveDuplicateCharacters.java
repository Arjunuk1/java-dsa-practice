import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemoveDuplicateCharacters {
    
    public static void main(String[] args) {
        
        String str;
        try (Scanner scn = new Scanner(System.in)) {
            str = scn.hasNextLine() ? scn.nextLine() : "";
        }

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        str.codePoints().forEach(set::add);

        for (int codePoint : set) {
            System.out.print(Character.toChars(codePoint));
        }
        System.out.println();
    }
}
