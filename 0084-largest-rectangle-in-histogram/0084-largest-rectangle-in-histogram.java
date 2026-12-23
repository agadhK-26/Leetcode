class Solution {
    public int largestRectangleArea(int[] heights) {
        int nsr[] = new int[heights.length];
        int nsl[] = new int[heights.length];
        int maxarea = 0;
        int currarea =0;
        Stack<Integer> s = new Stack<>();
        //right
        for(int i=heights.length-1;i>=0;i--){
            while(!s.isEmpty()&&heights[s.peek()]>=heights[i]){
                s.pop();
            }
            if(s.isEmpty()){
             nsr[i]=heights.length;
            }
            else{
                nsr[i] = s.peek();

            }
            s.push(i);

        }
        //left
        s = new Stack<>();
        for(int j=0;j<heights.length;j++){
            while(!s.isEmpty()&&heights[s.peek()]>=heights[j]){
                s.pop();
            }
            if(s.isEmpty()){
             nsl[j]=-1;
            }
            else{
                nsl[j] = s.peek();

            }
            s.push(j);


        }
        for(int i =0;i<heights.length;i++){
            int ht = heights[i];
            int width = nsr[i]-nsl[i]-1;
            currarea = ht*width;
           if(maxarea<currarea){
    maxarea = currarea;
}
        }
        return maxarea;


        
    }
}