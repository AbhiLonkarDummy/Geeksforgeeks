public class jewels {
    public static int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for (char jewel: jewels.toCharArray()){
            for (int i = 0; i < stones.length(); i++) {
                if (jewel == stones.charAt(i)){
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(numJewelsInStones("aA", "aAAbbbb"));
    }
}
