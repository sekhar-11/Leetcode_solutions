class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> list = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return list;
        }
        Arrays.sort(nums);
        //loop for verifying elements
       for (int i = 1; i < nums.length; i++) {
            int current = nums[i - 1] + 1;

            while (current < nums[i]) {
                list.add(current);
                current++;
            }
        }
       

        return list;

    }
}