class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] ans=new int[nums.length];
        int n=nums.length/2;
        int [] a=new int[n];
        int[] b=new int[n];
        int q=0;
            int p=0;
        for(int i=0;i<nums.length;i++){
            
            if(nums[i]>0){
                a[p++]=nums[i];
            }else{
                b[q++]=nums[i];
            }
        }
        for(int i=0;i<n;i++){
            ans[2*i]=a[i];
            ans[2*i+1]=b[i];
        }
        return ans;
        
    }
}