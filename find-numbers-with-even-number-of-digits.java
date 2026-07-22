class Solution {
    public int findNumbers(int[] nums) {
        int[] nod = new int[nums.length];
        int r,count,temp, evencount=0;
        for(int i=0;i<nums.length;i++){
            count=0;
            temp=nums[i];
            while(temp!=0){
                r=temp%10;
                temp = temp/10;
                count++;
            }
            nod[i]=count;
        }
        for(int i=0;i<nod.length;i++){
            if(nod[i]%2==0){
                evencount++;
            }
        }
        return evencount;
    }
}