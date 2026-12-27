
class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n - 1;
        int ans = Integer.MAX_VALUE;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (nums[mid] <= nums[n - 1]) {
                // Store possible minimum
                ans = nums[mid];
                // Move to left
                e = mid - 1;
            }
            else {
                // Move to right
                s = mid + 1;
            }
        }
        return ans;
    }
}
