class Solution {
    public int smallestNumber(int n, int t) {
        int r,product=1;
        int dup = n;
        while(n!=0){
            r = n%10;
            product*=r;
            n = n/10;
        }
        if(product%t != 0){
            return smallestNumber(dup+1,t);
        }
        else{
            return dup;
        }
    }
}