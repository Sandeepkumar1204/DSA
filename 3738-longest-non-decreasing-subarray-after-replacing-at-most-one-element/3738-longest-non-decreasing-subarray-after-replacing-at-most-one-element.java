class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1;
        int prevLen = 0;
        int l = 0;

        while (l < n) {
            int r = l;
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }

            int currLen = r - l + 1;
            ans = Math.max(ans, Math.min(n, currLen + 1));

            if (l > 0) {
                boolean canMerge = (prevLen == 1) 
                                || (currLen == 1) 
                                || (nums[l - 2] <= nums[l]) 
                                || (nums[l - 1] <= nums[l + 1]);
                if (canMerge) {
                    ans = Math.max(ans, prevLen + currLen);
                }
            }

            prevLen = currLen;
            l = r + 1;
        }

        return ans;
    }
}
