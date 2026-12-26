class Solution {
    public int mostWordsFound(String[] sentences) {
        
        int max=0;;
        
        for(String j:sentences){
            int count=1;
            //String c=sentences[j];
            for(int i=0;i<j.length();i++){
                char ch=j.charAt(i);
                if(ch==' '){
                    count++;
                }
            }
            max=Math.max(max,count);

        }return max;
    }
}