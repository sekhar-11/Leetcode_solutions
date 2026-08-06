class Solution {
    public int removeDuplicates(int[] a) {
        int j=1;
        int dup;
        for(int i=1;i<a.length;i++){
              dup =a[i];
            if(dup != a[i-1]){
                a[j] = dup;
                j++;
            }
        }
        return j;
    }
}