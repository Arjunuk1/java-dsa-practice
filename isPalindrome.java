import java.util.*;

public class isPalindrome {
    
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
