class Solution {
    public int maxProduct(int[] nums) {
        //int sum=Integer.MIN_VALUE;
        int n=0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                int sum=(nums[i]-1)*(nums[j]-1);
            
             n=Math.max(n,sum);
            }
           // return n;
            
        }return n;
    }
}