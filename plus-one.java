class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length-1;
        int carry = 0;
        if(digits[n]!=9){
            digits[n]+=1;
            return digits;
        }
        
        for(int i=n; i>=0 ; i--){
            
            if(digits[i] == 9){
                digits[i] = 0;
                carry = 1;
            }
            else{
                digits[i]=digits[i]+carry;
                return digits;
            }
           
        }
        int[] newarr = new int[digits.length+1];
        newarr[0]=1;
       return newarr;
    }
}