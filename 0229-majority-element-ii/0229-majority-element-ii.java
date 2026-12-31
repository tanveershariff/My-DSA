class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        List<Integer> res = new ArrayList<>();
        Arrays.sort(nums);
        int element = 0;
        int count = 0;

        for(int i=0; i<n; i++) {
            if(count == 0) {
                element = nums[i];
                count++;
            }
            else if(element == nums[i]) {
                count++;
            }
            else {
                if(count>n/3)
                    res.add(element);
                count = 1;
                element = nums[i];
            }
        }
        if(count>n/3)
            res.add(element);

        return res;
    }
}