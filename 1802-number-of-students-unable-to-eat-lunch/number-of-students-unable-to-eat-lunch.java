import java.util.*;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> queue = new LinkedList<>();

        // Put all students into the queue
        for (int student : students) {
            queue.add(student);
        }

        int i = 0; // points to current sandwich
        int count = 0; // students who have been skipped

        while (!queue.isEmpty()) {

            // Student at front wants the current sandwich
            if (queue.peek() == sandwiches[i]) {

                // Student takes sandwich
                queue.poll();

                // Move to next sandwich
                i++;

                // Reset skipped count
                count = 0;

            } else {

                // Student goes to the back
                queue.add(queue.poll());

                count++;
            }

            // Everyone remaining has been skipped
            if (count == queue.size()) {
                break;
            }
        }

        return queue.size();
    }
}