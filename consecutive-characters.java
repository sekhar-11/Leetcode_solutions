class Solution {
    public int maxPower(String s) {
        int power = 1;
        int max=1;
        char[] str = s.toCharArray();

        for(int i=1;i<str.length;i++){
           if(str[i] == str[i-1]){
            power++;
           }else{
            power = 1;
           }
           max = Math.max(max,power);

        }
        return max;
    }
}