class Solution {
    public int removeElement(int[] a, int val) {
        int j=0;
        for(int i=0;i<a.length;i++){
            if(a[i]!=val){
                int temp = a[i];
                a[i] =a[j];
                a[j] = temp;
                j++;
            }
        }
        return j;
    }
}