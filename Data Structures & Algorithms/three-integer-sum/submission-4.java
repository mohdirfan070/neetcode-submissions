class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        int i = 0;
        while (i < nums.length - 2) {
            int lp = i + 1;
            int rp = nums.length - 1;
            while (lp < rp) {
                if (nums[i] + nums[lp] + nums[rp] == 0) {
                    if (list.contains(Arrays.asList(nums[i], nums[lp], nums[rp]))) {
                        lp++;
                        rp--;
                    } else {
                        list.add(Arrays.asList(nums[i], nums[lp], nums[rp]));
                        lp++;
                        rp--;
                    }

                } else if (nums[i] + nums[lp] + nums[rp] < 0) {
                    lp++;
                } else {
                    rp--;
                }
            }
            i++;
        }
        return list;
    }
}