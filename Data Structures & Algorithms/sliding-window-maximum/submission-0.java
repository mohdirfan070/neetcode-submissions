
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] arr = new int[n - k + 1];

        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>((a, b) -> b - a);

        int left = 0;
        int index = 0;

        for (int right = 0; right < n; right++) {

            maxHeap.offer(nums[right]);

            if (right - left + 1 == k) {

                arr[index++] = maxHeap.peek();

                maxHeap.remove(nums[left]);

                left++;
            }
        }

        return arr;
    }
}
