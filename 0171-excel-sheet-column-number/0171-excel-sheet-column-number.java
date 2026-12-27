class Solution {
    public int titleToNumber(String columnTitle) {
        int result=0;
        int val=0;
        for(int i=0;i<columnTitle.length();i++){
            char ch=columnTitle.charAt(i);
            val=ch-'A'+1;
            result=result*26+val;

        }
        return result;
        
    }
}