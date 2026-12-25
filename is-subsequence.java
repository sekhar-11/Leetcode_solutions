class Solution {
    public boolean isSubsequence(String s, String t) {
        char[] str = s.toCharArray();
        char[] tar = t.toCharArray();

        if (str.length == 0) {
            return true;
        }

        int k = 0;
        int count = 0;

        for (int i = 0; i < tar.length; i++) {
            if (str[k] == tar[i]) {
                count++;
                k++;

                if (k == str.length) {
                    break;
                }
            }
        }

        return count == str.length;
    }
}