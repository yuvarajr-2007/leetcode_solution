class Solution {
    public int minSteps(String s, String t) {
        int freq[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<t.length();i++){
            char ch1=t.charAt(i);
            freq[ch1-'a']--;
        }
        int maxcount=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                maxcount+=freq[i];
            }
        }
        return maxcount;
    }
}