import java.util.*;

public class isPalindrome {
    
    /**
     * Checks whether the list reads the same from both ends without modifying it.
     *
     * @param list list to inspect
     * @return {@code true} when the list is a palindrome; {@code false} for null
     */
    public static boolean palindrome(LinkedList<Integer> list){
        if (list == null) {
            return false;
        }

        ListIterator<Integer> left = list.listIterator();
        ListIterator<Integer> right = list.listIterator(list.size());
        for (int i = 0; i < list.size() / 2; i++) {
            if (!Objects.equals(left.next(), right.previous())) {
                return false;
            }
        }
        return true;
    }
}
