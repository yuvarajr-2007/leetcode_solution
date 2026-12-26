class Solution {
    public int differenceOfSum(int[] nums) {
        int sum=0;
        int digit=0;
        int sum1=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        for(int j=0;j<nums.length;j++){
            int temp=nums[j];
            if(temp>=10){
            while(temp>0){
                digit=temp%10;
                sum1+=digit;
                temp=temp/10;


            }
            }
            else{
                sum1+=nums[j];
            }
            


        }
        return Math.abs(sum-sum1);
    }
}