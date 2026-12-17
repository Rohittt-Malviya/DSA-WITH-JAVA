class Solution {
    public int countPairs(List<Integer> nums, int target) {
       // int count=0;
        int s=0;
       int[] num=new int[nums.size()];
       for(int i=0;i<nums.size();i++){
        num[i]=nums.get(i);
       }
        int e=num.length;
        int count=0;
        for(int i=0;i<e;i++){
            for(int j=i+1;j<e;j++){
                if(num[i]+num[j]<target){
                    count++;
                }
            }
        }return count;
    }
}