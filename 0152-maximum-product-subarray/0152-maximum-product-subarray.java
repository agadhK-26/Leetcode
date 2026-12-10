class Solution {
    public int maxProduct(int[] nums) {
        int maxprod = Integer.MIN_VALUE;
        int currprod =1;
        for(int i=0;i<nums.length;i++){
            currprod=currprod*nums[i];
            maxprod = Math.max(maxprod,currprod);
            if(currprod==0){
                currprod=1;
            }
        }
        currprod =1;
        for(int j=nums.length-1;j>=0;j--){
            currprod=currprod*nums[j];
             maxprod = Math.max(maxprod,currprod);
            if(currprod==0){
                currprod=1;
            }
           

        }
        return maxprod;
    }
}