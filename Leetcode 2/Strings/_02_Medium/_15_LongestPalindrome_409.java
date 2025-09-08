import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class _15_LongestPalindrome_409 {
    // TODO - We have to return the length of the longest palindrome possible based on the string given to us
    // ex. abccccdd -> Longest possible palindrome -> dccaccd -> length = 7 so we return 7
    // ! Note -> Lowercase and uppercase characters are different so A != a, meaning Aa is not a palindrome

    // ? Idea - How about we store all the characters from the string into a hashmap.
    // ? Observation that was made -> When we have even number of a character we can put it on the boundary of the newer palindromic string
    // ? Where as the character (single) can be put in the middle

    // * Steps -> 1. Put all the characters in the hashmap
    // * 2. Put the characters who are present even number of times in the result

    public static void longestPalindrome(String s) {
        int resLen = 0;
        boolean hasOdd = false;
        HashMap<Character, Integer> countsMap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            countsMap.put(ch, countsMap.getOrDefault(ch, 0) + 1);
        }
        for (int val : countsMap.values()) {
            resLen += (val / 2) * 2;
            if (val % 2 == 1) {
                hasOdd = true;
            }
        }
        if (hasOdd) resLen += 1;
        System.out.println(resLen);
    }

    // ? Approach 2 -> Using a countsArray
    public static int longestPalindromeOpt(String s) {
        int resLen = 0;
        boolean hasOdd = false;
        int[] countsArr = new int[256];
        for (int i = 0; i < s.length(); i++) {
            int pos = s.charAt(i);
            countsArr[pos]++;
        }
        for (int count : countsArr) {
            resLen += (count / 2) * 2;
            if (count % 2 == 1) {
                hasOdd = true;
            }
        }
        return hasOdd ? resLen + 1 : resLen;
    }

    public static void main(String[] args) {
        System.out.println((longestPalindromeOpt("abccbaazyzytwtfg")));
    }
}
