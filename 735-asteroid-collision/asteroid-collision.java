class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < asteroids.length; i++) {

            boolean flag = true;

            while (flag && !st.isEmpty()
                    && asteroids[i] < 0
                    && st.peek() > 0) {

                if (Math.abs(asteroids[i]) > st.peek()) {
                    st.pop();
                }
                else if (st.peek() > Math.abs(asteroids[i])) {
                    flag = false;
                }
                else {
                    st.pop();
                    flag = false;
                }
            }

            if (flag) {
                st.push(asteroids[i]);
            }
        }

        int[] res = new int[st.size()];

        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = st.pop();
        }

        return res;
    }
}