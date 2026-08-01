class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int max = 0;
        int count = 1;
        if(nums.length == 1){
            return 1;
        }

        for(int i = 0;i<=nums.length;i++){
            if(i == nums.length-1){
                break;
            }
            if(nums[i] < nums[i+1]){
                count++;
            }
            else{
                count = 1;
            }
            max = Math.max(max,count);
        }
        return max;
    }
}