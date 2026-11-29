class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int globmax = 0;
        int curr = 0;
        int premax = 0;
        int premin = 0;
        for(int n : nums) {
            curr += n;
            premax = Math.max(premax, curr);
            premin = Math.min(premin, curr);
            globmax = Math.max(globmax, Math.max(Math.abs(curr-premax), Math.abs(curr-premin)));
        }
        return globmax;
    }
}