class Solution {
    public int firstMatchingIndex(String s) {
        int l=0;
        int r=s.length()-1;
        while(l<=r){
            char c=s.charAt(l);
            char h=s.charAt(r);
            if(c==h)return l;
            l++;
            r--;
        }return -1;

    }
}