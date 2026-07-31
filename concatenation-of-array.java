class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[2*nums.length];
        int count = 0;
        int k=0;

        for(int i=0;i<=nums.length;i++){
            if(i == nums.length){
                i=0;
                count++;
            }
            if(count == 2){
                break;
            }
            ans[k] = nums[i];
            k++;
        }
        return ans;
    }
}
