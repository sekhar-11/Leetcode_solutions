class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        if(n == 1 || n==0){
            return false;
        }
       for(int x:nums){
        if(set.contains(x)){
            return true;
        }
        set.add(x);
       }
            return false;
    }
}
