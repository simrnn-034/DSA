/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {

        int[][] matrix = new int[m][n];

        // Fill matrix with -1
        for (int i = 0; i < m; i++) {
            Arrays.fill(matrix[i], -1);
        }

        int[][] directions = {
            {0, 1},   // right
            {1, 0},   // down
            {0, -1},  // left
            {-1, 0}   // up
        };

        int r = 0, c = 0;
        int dir = 0;

        while (head != null) {

            matrix[r][c] = head.val;
            head = head.next;

            int nr = r + directions[dir][0];
            int nc = c + directions[dir][1];

            // If next position is invalid or already filled
            if (nr < 0 || nr >= m || nc < 0 || nc >= n || matrix[nr][nc] != -1) {
                dir = (dir + 1) % 4;

                nr = r + directions[dir][0];
                nc = c + directions[dir][1];
            }

            // Move to next position
            r = nr;
            c = nc;
        }

        return matrix;
    }
}