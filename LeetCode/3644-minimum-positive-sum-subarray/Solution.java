class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min=100000000;
        for(int i=0;i<nums.size();i++){
            for(int j=i;j<nums.size();j++){
                int sum=0;
                int len=j-i+1;
                if(len<=r && len>=l){
                    for(int k=i;k<=j;k++){
                        sum+=nums.get(k);

                    }
                    if(sum>0){
                        min=Math.min(min,sum);
                    }
                }
                
            }
        }
        if(min==100000000)return -1;
        return min;
    }
}