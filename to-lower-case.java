class Solution {
    public String toLowerCase(String s) {
        char[] c = s.toCharArray();
        String str;
        for(int i=0;i<c.length;i++){
            if(c[i]>=65 && c[i]<=90){
                c[i]=(char)(c[i]+32);
            }
        }
        str=new String(c);
        return str;
    }
}