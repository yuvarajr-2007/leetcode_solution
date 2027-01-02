class Solution {
    public boolean detectCapitalUse(String word) {
        int ascii=0;
        int  cap=0;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(ch>=65 && ch<=90){
                cap++;
            }
        }
        if(cap==word.length()){
            return true;
        }
        else if(cap==0){
            return true;
        }
        char ch1=word.charAt(0);
        if( (cap==1)&&(ch1>=65 && ch1<=90)){
            return true;
        }
        else{
            return false;
        }
        
              
        
    }
}