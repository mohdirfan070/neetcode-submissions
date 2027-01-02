class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int right = 0;
        int left = 0;
        int index = 0;
        Queue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        int[] arr = new int[nums.length - k + 1];

        while (right < nums.length) {
            maxHeap.offer(nums[right]);
            if (right - left + 1 == k) {
                arr[index++] = maxHeap.peek();
                maxHeap.remove(nums[left]); 
                left++;
            }
            right++;
        }
        return arr;
    }
}
