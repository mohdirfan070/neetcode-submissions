class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] arr = new int[nums.length];
        int[] preffix = new int[nums.length];
        int[] suffix = new int[nums.length];

        preffix[0] = 1;
        suffix[nums.length - 1] = 1;

        // Left
        // <-------
        for (int i = 0; i < nums.length - 1; i++) {
            preffix[i + 1] = preffix[i] * nums[i];
        }

        // ------>
        // Right
        for (int i = nums.length - 1; i > 0; i--) {
            suffix[i - 1] = suffix[i] * nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            arr[i] = preffix[i] * suffix[i];
        }
        return arr;
    }
}
