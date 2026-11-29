class Solution {
    public int countPartitions(int[] nums) {
        int sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
             sum=sum+nums[i];
        }
        int r=0;
        for(int i=nums.length-2;i>=0;i--){
            int ans=0;
               r+=nums[i];
               int l=sum-r;
            ans=Math.abs(l-r);
            //sum=ans;
            if(ans%2==0){
                count++;
            }
        }return count;
    }
}