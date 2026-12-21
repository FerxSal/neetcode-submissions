class Solution {
   
   
    public int[] maxSlidingWindow(int[] nums, int k) {
     Deque<Integer> deque = new ArrayDeque<>();
            int[] result = new int[nums.length - k + 1];

            for (int i = 0; i < nums.length; i++) {

                // Remove indexes outside the window
                while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                    deque.pollFirst();
                }

                // Remove smaller values from the back
                while (!deque.isEmpty() &&
                        nums[deque.peekLast()] <= nums[i]) {
                    deque.pollLast();
                }

                // Store current index
                deque.offerLast(i);

                // Record maximum
                if (i >= k - 1) {
                    result[i - k + 1] = nums[deque.peekFirst()];
                }
            }

            return result;
        }
}

