class Solution {
    public String reversePrefix(String word, char ch) {
        int count=0;
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<word.length();i++){
        char c=word.charAt(i);
        count++;
        ans.append(c);
        if(c==ch){
            break;
        }
        if(count==word.length()){
            return word;
        }
        

        }
        
        ans=ans.reverse();
        return ans+word.substring(count);
        
    }
}