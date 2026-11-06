import java.util.HashMap;

public class LongestUniqueSubstring {

    public static int lengthOfLongestSubstring(String str) {
        HashMap<Character, Integer> map = new HashMap<>();

        int maxLength = 0;
        int start = 0;

        for (int end = 0; end < str.length(); end++) {
            char current = str.charAt(end);

            if (map.containsKey(current)) {
                start = Math.max(start, map.get(current) + 1);
            }

            map.put(current, end);
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String input = "abcabcbb";

        int result = lengthOfLongestSubstring(input);

        System.out.println("Longest substring length: " + result);
    }
}