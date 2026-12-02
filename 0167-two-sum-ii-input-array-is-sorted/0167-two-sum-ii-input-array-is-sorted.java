class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int left=0;
        int right=nums.length-1;
        while(left<right){
            int s=nums[left]+nums[right];
             if(s==target){
                return new int[]{left+1,right+1};
            }
            else if(s>target){
                right--;
            }else {
                left++;
            }
        }return new int[]{};
    }
}