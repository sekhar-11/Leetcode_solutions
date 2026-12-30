class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        map<string,int>res;
        for(auto i: arr)
        {
            res[i]++;
        }
        for(auto i :arr)
        {
            if(res[i]==1)
            {
                k--;
            }
            if(k==0)
            return i;
        }
        return "";
    }
};