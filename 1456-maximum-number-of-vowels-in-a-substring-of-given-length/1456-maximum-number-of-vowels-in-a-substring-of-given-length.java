class Solution {
    static boolean isvowel(char c){
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
    }
    public int maxVowels(String s, int k) {
        int count=0;
        int maxcount;
        for(int i=0;i<k;i++){
            if(isvowel(s.charAt(i))){
                count++;
            }
        }
        maxcount=count;

        for(int i=k;i<s.length();i++){
            char enter=s.charAt(i);
            char leaving=s.charAt(i-k);
            if(isvowel(enter)){
                count++;
            }
            if(isvowel(leaving)){
                count--;
            }
            if(count>maxcount){
                maxcount=count;
            }


        }
        return maxcount;

        
    }
}