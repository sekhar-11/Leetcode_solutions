class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> list = new ArrayList<>();
        int r,x;
        for(int i=left;i<=right;i++){
            x=i;
            while(x!=0){
                r = x%10;
                if(r==0 || i%r != 0){
                    break;
                }
                
                x=x/10;
            }
            if(x==0){
                list.add(i);
            }
        }
        return list;
        
    }
}