class Solution {
    public int[] twoSum(int[] numbers, int target) {
       int[] index = new int[2];
       int left,right,sum=0;
       left = 0;
       right = numbers.length-1;
       while(left<right){
        sum = numbers[left] + numbers[right];
        if(sum == target){
            index[0] = left+1;
            index[1] = right+1;
            break;
        }
        if(sum<target){
            left++;
        }
        else{
            right--;
        }
       }
       return index;
        }
}
