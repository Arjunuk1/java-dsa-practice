public class validAnagram {
        public boolean isAnagram(String s, String t) {
        if (s == null || t == null) return false;
        if (s.length() != t.length()) return false;

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char first = s.charAt(i);
            char second = t.charAt(i);
            if (first < 'a' || first > 'z' || second < 'a' || second > 'z') {
                return false;
            }
            freq[first - 'a']++;
            freq[second - 'a']--;
        }        
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}
