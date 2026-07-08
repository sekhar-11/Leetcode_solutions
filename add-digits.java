class Solution {
    public int addDigits(int num) {
        if(num<=9){
            return num;
        }
        
        return addDigits(sum(num));
    }
    public int sum(int result){
        int r,sum=0;
        while(result!=0){
            r=result%10;
            sum+=r;
            result=result/10;
        }
        return sum;
    }

}