class Solution {
    public int maxArea(int[] heights) {
        int lp = 0;
        int rp = heights.length - 1;
        int maxArea = 0;
        while (lp < rp && rp < heights.length) {
            int currentArea = 0;
            currentArea = Math.abs(lp - rp) * Math.min(heights[lp], heights[rp]);
            maxArea = Math.max(maxArea, currentArea);
            if (heights[lp] < heights[rp]) {
                lp++;
            } else {
                rp--;
            }
        }
        return maxArea;
    }
}
