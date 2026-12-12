class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        for(int i=0; i<nums.length; i++){
            if(Math.abs(nums[i]) > max1){
                max2 = max1;
                max1 = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i]) > max2){
                max2 = Math.abs(nums[i]);
            }
        }
        return max1 * max2 * 100000;
    }
}