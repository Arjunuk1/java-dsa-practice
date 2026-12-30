public class countBIts {
    /**
     * Counts the set bits in the 32-bit representation of {@code n}.
     *
     * @param n integer whose bits are counted
     * @return number of set bits, from 0 through 32
     */
    public int countbits(int n){
        return Integer.bitCount(n);
    }
}


