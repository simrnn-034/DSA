class Solution {
    public int maximumLengthSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        int i = 0;
        int max = 0;

        for (int j = 0; j < s.length(); j++) {
            char ch = s.charAt(j);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.get(ch) > 2) {
                char c = s.charAt(i);

                map.put(c, map.get(c) - 1);

                i++;
            }

            max = Math.max(max, j - i + 1);
        }

        return max;
    }
}