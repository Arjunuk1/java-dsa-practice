import java.util.Scanner;

/** Counts character categories by Unicode code point; only the five basic Latin vowels are vowels. */
public class CountCharacters {
    
    public static void main(String[] args) {
        
        try (Scanner scn = new Scanner(System.in)) {
            final String str = scn.hasNextLine() ? scn.nextLine() : "";

            int vowels = 0, consonants = 0, digits = 0, special = 0;

            for (int i = 0; i < str.length();) {
                final int codePoint = str.codePointAt(i);
                i += Character.charCount(codePoint);

                if (Character.isLetter(codePoint)) {
                    final int lowerCaseCodePoint = Character.toLowerCase(codePoint);
                    if (lowerCaseCodePoint == 'a' || lowerCaseCodePoint == 'e'
                            || lowerCaseCodePoint == 'i' || lowerCaseCodePoint == 'o'
                            || lowerCaseCodePoint == 'u') {
                        vowels++;
                    } else {
                        consonants++;
                    }
                } else if (Character.isDigit(codePoint)) {
                    digits++;
                } else {
                    special++;
                }
            }

            System.out.println("Vowels = " + vowels);
            System.out.println("Consonants = " + consonants);
            System.out.println("Digits = " + digits);
            System.out.println("Special Characters = " + special);
        }
    }
}
