class Solution {
    public int missingNumber(int[] nums) {
        int expected=0;
        int actual=0;

        for(int i=0;i<=nums.length;i++){
            expected+=i;
        }
        for(int i=0;i<nums.length;i++){
            actual+=nums[i];
        }
        return expected-actual;
      
        
    }
}