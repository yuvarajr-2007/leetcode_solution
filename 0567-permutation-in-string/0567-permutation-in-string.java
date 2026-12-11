class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k=s1.length();
        int n=s2.length();
        if(k>n){
            return false;

        }
        
        int[] s1freq=new int[26];
        int[] freq=new int[26];
        for(int i=0;i<k;i++){
            s1freq[s1.charAt(i)-'a']++;
            freq[s2.charAt(i)-'a']++;
        }

            if(Arrays.equals(s1freq,freq)){
                return true;
            }
        

            for(int i=k;i<n;i++){
                char enter=s2.charAt(i);
                char leaving=s2.charAt(i-k);

                freq[enter-'a']++;
                freq[leaving-'a']--;
                if(Arrays.equals(s1freq,freq)){
                    return true;
                }
            
        }
        return false;
    }
}