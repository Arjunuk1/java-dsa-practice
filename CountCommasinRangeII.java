public class CountCommasinRangeII {
        public long countCommas(long n) {
        
        long ans = 0;
        long start = 1000;
        long commas = 1;
        
        while (start <= n) {
            
            long end = start > Long.MAX_VALUE / 1000
                    ? n
                    : Math.min(n, start * 1000 - 1);
            
            ans = Math.addExact(ans, Math.multiplyExact(end - start + 1, commas));
            
            if (end == n) {
                break;
            }
            start = end + 1;
            commas++;
        }
        
        return ans;
    }
}
