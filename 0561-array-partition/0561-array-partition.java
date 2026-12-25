class Solution {
    public int arrayPairSum(int[] nums) {
        int s=0;
        Arrays.sort(nums);
        int e=nums.length-1;
        int max=0;
        while(s<e){
            //for(int i=1;i<e-1;i++){
                int sum=Math.min(nums[s],nums[s+1]);
                max+=sum;
                s+=2;
               // e--;
        }
        return max;

        

    }
}