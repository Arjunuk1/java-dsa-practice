public class sumOfFirstAndLast {
    public int firstDigit(int n){
        long absolute = Math.abs((long) n);
        while (absolute >= 10) {
            absolute /= 10;
        }
        return (int) absolute;
    }

    public int sumOfDigits(int n){
        long absolute = Math.abs((long) n);
        int last = (int) (absolute % 10);
        int first = firstDigit(n);
        return last + first;
    }
}



