class Solution {
    public int maximumWealth(int[][] accounts) {
        int m = accounts.length;
        int[] sums = new int[m];
        int max;
        for(int i=0;i<m;i++){
            for(int j=0;j<accounts[i].length;j++){
                sums[i]+=accounts[i][j];
            }
        }
        max = sums[0];
        for(int i=1;i<m-1;i++){
            if(sums[i]>max){
                max = sums[i];
            }
        }
        return max;
       
    }
}