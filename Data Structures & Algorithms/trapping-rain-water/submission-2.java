class Solution {
    public int trap(int[] height) {
        // int[] lmax = new int[height.length];
        // int[] rmax = new int[height.length];
        // int totalStoredWater = 0;
        // int leftMax = height[0];
        // int rightMax = height[height.length - 1];

        // for (int i = 0; i < height.length; i++) {
        //     if (height[i] > leftMax) {
        //         leftMax = height[i];
        //         lmax[i] = leftMax;
        //     } else {
        //         lmax[i] = leftMax;
        //     }

        //     if (height[height.length - 1 - i] > rightMax) {
        //         rightMax = height[height.length - 1 - i];
        //         rmax[height.length - 1 - i] = rightMax;
        //     } else {
        //         rmax[height.length - 1 - i] = rightMax;
        //     }
        // }
        // for (int i = 0; i < height.length; i++) {
        //     totalStoredWater += Math.min(lmax[i], rmax[i]) - height[i];
        // }
        
        int[] ans = new int[height.length];
        int lp = 0;
        int rp = height.length - 1;
        int lmax = 0;
        int rmax = 0;
        while(lp < rp) {
            if(height[lp] < height[rp]) {
               if(lmax < height[lp]){
                lmax = height[lp];
                ans[lp] = lmax - height[lp] ;
               }else{ 
                ans[lp] = lmax - height[lp] ;
               }
                lp++;
            }else{ 
                if(rmax < height[rp]){
                rmax = height[rp];
                ans[rp] = rmax - height[rp] ;
               }else{ 
                ans[rp] = rmax - height[rp] ;
               }
                rp--;
            }
        }
            int totalStoredWater = 0;
            for(int ele:ans){
                totalStoredWater+= ele;
            }
            return totalStoredWater;
    }
}
