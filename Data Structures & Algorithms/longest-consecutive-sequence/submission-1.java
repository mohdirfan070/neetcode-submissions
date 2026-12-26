class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longestSubSequence = 1;

        for (int num : set) {
            if (set.contains(num - 1)) {
                continue;
            } else {
                int currentNum = num;
                int currentSubSeq = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentSubSeq++;
                }

                longestSubSequence = Math.max(
                    longestSubSequence, currentSubSeq
                );
            }
        }

        return longestSubSequence;
    }
}