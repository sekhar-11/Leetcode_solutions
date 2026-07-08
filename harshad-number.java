class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int n=x;
        int r,sum=0;
        while(n!=0){
            r=n%10;
            sum+=r;
            n=n/10;
        }
        return x%sum==0 ? sum : -1;
    }
}