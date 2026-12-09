class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int max = 0;
        StringBuilder str = new StringBuilder();
        for(int right = 0; right < s.length(); right++) {
            while(str.indexOf("" + s.charAt(right)) != -1) {
                str.deleteCharAt(0);
                left++;
            }
            str.append(s.charAt(right));
            max = Math.max(max, str.length());
        }
        return max;
    }
}
