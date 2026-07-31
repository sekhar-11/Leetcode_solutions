class Solution {
    public char repeatedCharacter(String s) {
        char[] str = s.toCharArray();
        boolean[] seen = new boolean[26];
        for(int i=0;i<str.length;i++){
           char ch = str[i];
           int index = ch - 'a';

           if(seen[index]){
            return ch;
           }
           seen[index] = true;

        }
        return ' ';
    }
}