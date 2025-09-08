package Digits;

public class Count_of_Digits {
    public static int lengthOfNumber(int num) {
//      Time complexity of theta(logn)
        int length = 0;
        while (num>0) {
            num = num/10;
            length++;
        }
        return length;

    }

    public static void main(String[] args) {
        System.out.println(lengthOfNumber(1));
    }
}
