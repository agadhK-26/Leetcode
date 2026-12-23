class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        int n = temperatures.length;
        int[] days = new int[n];

        for(int i = n-1;i>=0;i--){
            while(!stack.isEmpty() && temperatures[stack.peek()]<=temperatures[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                days[i] = 0;
            }
            else{
                days[i] = stack.peek() - i;
            }
            stack.push(i);
        }

        return days;

    }
}