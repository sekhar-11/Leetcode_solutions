class Solution {
    public int thirdMax(int[] nums) {
        long x = Long.MIN_VALUE;
        long y = Long.MIN_VALUE;
        long z = Long.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i] == x || nums[i] == y || nums[i] == z) {
                continue;
            }
            if(x<=nums[i]){
                z=y;
                y=x;
                x=nums[i];
            }
            else if(y<=nums[i]){
                z=y;
                y = nums[i];
            }
            else if(z<nums[i]){
                z = nums[i];
            }
        }
     
       
        return (z==Long.MIN_VALUE)?(int)x:(int)z;
    }
}