class Solution {
    public int maxArea(int[] height) {
        int left =0;
        int right=height.length-1;
        int ht=0;
        int length=0;
        int maxarea=Integer.MIN_VALUE;
        while(left<right){
            ht = Math.min(height[left], height[right]);
            length = right-left;
            maxarea = Math.max(maxarea,ht*length);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right --;
            }
        }
        return maxarea;
        
    }
}