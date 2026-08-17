class Solution {
    public int minTimeToType(String word) {
        int ans = 0;
        char prev = 'a';

        for (char ch : word.toCharArray()) {
            int diff = Math.abs(ch - prev);
            ans += Math.min(diff, 26 - diff);
            ans++; // type the character
            prev = ch;
        }

        return ans;
    }
}