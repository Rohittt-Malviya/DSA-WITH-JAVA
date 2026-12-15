class Solution {
    public int smallestIndex(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
             int n=nums[i];
             while(n!=0){
                int a=n%10;
                sum=sum+a;
                n/=10;
             }
            if(i==sum){
                return i;
            }
            sum=0;
        }return -1;
    }
}