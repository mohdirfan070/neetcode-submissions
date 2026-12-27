class Solution {
    public int trap(int[] height) {
        int[] lmax = new int[height.length];
        int[] rmax = new int[height.length];
        int totalStoredWater = 0;
        int leftMax = height[0];
        int rightMax = height[height.length - 1];

        for(int i = 0; i < height.length; i++) {
            if(height[i] > leftMax){
                leftMax = height[i];
                lmax[i] = leftMax; 
            }else{
                lmax[i] = leftMax; 
            }
            
            if(height[height.length - 1 - i] > rightMax){
                rightMax = height[height.length - 1 - i];
                rmax[height.length - 1 - i] = rightMax; 
            }else{
                rmax[height.length - 1 - i] = rightMax; 
            }

        }   
         for(int i = 0; i < height.length; i++) {
            totalStoredWater += Math.min(lmax[i],rmax[i]) - height[i]; 
            }

        return totalStoredWater;

    }
}
