class Solution {
    public int minPairSum(int[] nums) {
      int l=0;
      Arrays.sort(nums);
      int r=nums.length-1;
      int Max=Integer.MIN_VALUE;
      int sum=0;
      while(l<r){
        sum=nums[l]+nums[r];
        Max=Math.max(sum,Max);
        sum=0;
        l++;
        r--;
      } return Max; 
    }
}