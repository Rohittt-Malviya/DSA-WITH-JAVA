class Solution {
    public int pivotInteger(int n) {
       int l=1;
       int r=n;
       int sum1=0;
       int sum2=0;
       while(l<=r){
        if(sum1<sum2){
            sum1+=l;
            l++;
        }else if(sum2<sum1){
            sum2+=r;
            r--;
        }else{
            if(l==r)return l;
        
         sum1+=l;
         
         sum2+=r;
        
            l++;
            r--;
        }
        
        
       } return -1;
    }
}