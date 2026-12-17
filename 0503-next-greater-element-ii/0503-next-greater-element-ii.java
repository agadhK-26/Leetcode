class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int newarr[] = new int[nums.length];
        for(int i=0;i<nums.length;i++){
           newarr[i]=-1;
            for(int j=1;j<nums.length;j++){
                int index = (i+j)%nums.length;
                if(nums[index]>nums[i]){
                    newarr[i] = nums[index];
                    break;
                }
                else{
                     newarr[i] = -1;
                }
            }
        }
        return newarr;
    }
}