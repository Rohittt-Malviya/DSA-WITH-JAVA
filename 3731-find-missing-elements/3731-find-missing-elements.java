class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> li=new ArrayList<>();
        Set<Integer> l=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            l.add(nums[i]);
        }
        int max=nums[0];
        int min=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<min){
                min=nums[i];
            }
            else if(nums[i]>max){
                max=nums[i];
            }
        }
        for(int i=min;i<=max;i++){
            if(!l.contains(i)){
                  li.add(i); 
            }
        }return li;
        
        
    }
}