class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] s2Arr = new int[26];
        int[] s1Arr = new int[26];

        int left = 0, right = 0;
        boolean isPermutation = false;

        for(int i = 0; i < s1.length(); i++ ) {
            s1Arr[s1.charAt(i) - 'a']++;
        }
        while (right < s2.length()) {
            s2Arr[s2.charAt(right) - 'a']++;
            if (right - left + 1 == s1.length()) {
            if(Arrays.equals(s1Arr,s2Arr)) {
                   isPermutation = true;
            }
                s2Arr[s2.charAt(left) - 'a']--;
                left++;     
            }
            right++;
        }
        return isPermutation;
    }
}
