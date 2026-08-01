class Solution {
    public int maxFreqSum(String s) {
        String vowels = "aeiou";
        int[] counts = new int[26];
        int vmax = 0;
        int cmax = 0;
        
        for(char c:s.toCharArray()){
            counts[c-'a']++;
        }

        for(int i=0;i<26;i++){
            char ch = (char)('a'+i);
            if(vowels.indexOf(ch)!=-1){
                vmax = Math.max(vmax,counts[i]);
            }
            else{
                cmax = Math.max(cmax,counts[i]);
            }
        }
        return vmax+cmax;
    }
}