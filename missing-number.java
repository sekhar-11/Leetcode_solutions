class Solution {
    public int missingNumber(int[] nums) {
        int miss;
        int n = nums.length;
        int sumofn = (n*(n+1))/2;
        int sumofa=0;
        for(int x:nums){
            sumofa+=x;
        }

        return sumofn-sumofa;
    }
}