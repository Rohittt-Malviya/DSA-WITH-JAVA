class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n=nums.length;
        int[] l=new int[n];
        int[] r=new int[n];
        int sum=0;

        for(int i=0;i<n;i++){
            l[i]=sum;
             sum=sum+nums[i];
           // l[i]=sum;
        } sum=0;
        r[n-1]=0;
        for(int i=n-2;i>=0;i--){
           
           sum=sum+nums[i+1];
           r[i]=sum;
        }
        
        for(int i=0;i<n;i++){
            int s=Math.abs(l[i]-r[i]);
            nums[i]=s;
        }return nums;
    }
}