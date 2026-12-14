public class RepeatedStringMatch {
        public int repeatedStringMatch(String a, String b) {
        if (a == null || b == null) {
            return -1;
        }
        if (b.isEmpty()) {
            return 0;
        }
        if (a.isEmpty()) {
            return -1;
        }

        StringBuilder str = new StringBuilder();
        int count = 0;
        
        while (str.length() < b.length()) {
            str.append(a);
            count++;
        }
        
        if (str.toString().contains(b)) {
            return count;
        }
        
        str.append(a);
        count++;
        
        if (str.toString().contains(b)) {
            return count;
        }
        
        return -1;
    }
}
