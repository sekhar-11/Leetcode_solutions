class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] sf = new int[2*n];

        for(int i=0;i<n;i++){
           sf[2*i] = nums[i];
           sf[2*i+1] = nums[i+n];
        }
        return sf;
    }
}