class Solution {
    public int removeDuplicates(int[] nums) {
        int k=0;
       
        for(int i=0;i<nums.length;i++){
            if(k<2){
                nums[k]=nums[i];
                k++;
            }
            else if(k>=2){
                if(nums[i]!=nums[k-2]){
                    nums[k]=nums[i];
                    k++;
                }
                
            }
        }
        return k;
        
    }
}