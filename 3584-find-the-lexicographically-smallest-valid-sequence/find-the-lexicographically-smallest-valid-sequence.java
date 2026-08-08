class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[] suffix = new int[n + 1];

        // suffix[i] = maximum number of characters
        // of word2 that can be matched using word1[i...]
        suffix[n] = 0;

        int j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1];

            if (j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                suffix[i] = Math.max(suffix[i], m - j);
                j--;
            }
        }

        int[] ans = new int[m];

        int pos = 0;
        boolean usedMismatch = false;

        for (int i = 0; i < m; i++) {

            while (pos < n) {

                // Remaining characters after choosing pos
                int remaining = m - i - 1;

                // Can remaining word2 characters be matched?
                if (n - pos - 1 < remaining) {
                    return new int[0];
                }

                boolean same =
                    word1.charAt(pos) == word2.charAt(i);

                // Case 1: exact match
                if (same) {
                    ans[i] = pos++;
                    break;
                }

                // Case 2: use our one allowed mismatch
                if (!usedMismatch &&
                    suffix[pos + 1] >= remaining) {

                    ans[i] = pos++;
                    usedMismatch = true;
                    break;
                }

                pos++;
            }

            if (pos > n) {
                return new int[0];
            }
        }

        return ans;
    }
}