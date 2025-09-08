public class _03_ConvertIntegerIntoSumOfTwoIntegers_1317 {
    // TODO - So we're given an integer and we have to return a 2 element array such that when added they sum up to the input integer
    // TODO - Now the catch here is that an integer fails if it has a zero in it
    // ! The range of numbers is - 2 to 10000

    // ? Let's solve this mini problem first, how can I detect if a 0 exists in an integer
    // ? Brute would be to convert the number into a string and then run a ascii check on it

    public static boolean hasZero(int n) {
        String str = Integer.toString(n);
        for (char ch : str.toCharArray()) {
            if (((int) ch - 47) == 0) {
                return true;
            }
        }
        return false;
    }

    public static int[] findInteger(int n) {
        int[] res = new int[2];
        int start = 1;
        int end = n - start;
        while (hasZero(start) || hasZero(end)) {
            start++;
            end--;
        }
        res[0] = start;
        res[1] = end;
        return res;
    }

    // ? Optimal way could be to simply use a modulo operator
    public static boolean hasZeroOpt(int n){
        while (n > 0){
            if (n%10 == 0){
                return true;
            }
            n/=10;
        }
        return false;
    }

    public static int[] findIntegerOpt(int n){
        int start = 1;
        int end = n-start;
        while (hasZeroOpt(start) || hasZeroOpt(end)){
            start++;
            end--;
        }
        return new int[] {start, end};
    }
    public static void main(String[] args) {
        int[] res = findIntegerOpt(11);
        for (int i : res) {
            System.out.println(i);
        }
    }
}

