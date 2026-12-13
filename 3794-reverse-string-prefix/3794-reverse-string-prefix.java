class Solution {
    public String reversePrefix(String s, int k) {
        String a="";
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            a=a+ch;
        }
        String r="";
        for(int i=k-1;i>=0;i--){
              char ch=a.charAt(i);
              r=r+ch;
        }return r+s.substring(k);
        
    }
}