class Solution {
    public int characterReplacement(String s, int k) {
        if(s.length() == 0) return 0;
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int right = 0;
        int maxFreq  = 0;
        int longest = 0;
        while( right < s.length()) {
            map.put(s.charAt(right), map.getOrDefault(s.charAt(right), 0) + 1);
            maxFreq = Math.max(maxFreq , map.get(s.charAt(right)));
            int window = right - left + 1;
            if(window - maxFreq > k) {
                map.put(s.charAt(left), map.get(s.charAt(left)) - 1);
                left++;
            }

            longest = Math.max(longest , right - left + 1);
        right++;
        }

        return longest;
    }   
}
