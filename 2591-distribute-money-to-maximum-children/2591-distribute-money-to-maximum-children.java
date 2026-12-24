class Solution {
    public int distMoney(int money, int children) {
        int count=0;
        if(money<children){
            return -1;
        }
        money=money-children;
        while(money>=7 && count<children){
            money=money-7;
            count++;
        }
        int remaining=children-count;

        if(remaining==0 && money>0){
            count--;
        }
        if(remaining==1 && money==3){
            count--;
        }
        return count;
        
    }
}