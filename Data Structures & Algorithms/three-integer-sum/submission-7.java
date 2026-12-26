class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        int i = 0;
        while (i < nums.length - 2) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                i++;
                continue;
            } else {
                int lp = i + 1;
                int rp = nums.length - 1;
                while (lp < rp) {
                    if (nums[i] + nums[lp] + nums[rp] == 0) {
                        list.add(Arrays.asList(nums[i], nums[lp], nums[rp]));
                        lp++;
                        rp--;
                        while (lp < rp && nums[lp] == nums[lp - 1]) {
                            lp++;
                        }

                        while (lp < rp && nums[rp] == nums[rp + 1]) {
                            rp--;
                        }
                    } else if (nums[i] + nums[lp] + nums[rp] < 0) {
                        lp++;
                    } else {
                        rp--;
                    }
                }
            }
            i++;
        }

        return list;
    }
}