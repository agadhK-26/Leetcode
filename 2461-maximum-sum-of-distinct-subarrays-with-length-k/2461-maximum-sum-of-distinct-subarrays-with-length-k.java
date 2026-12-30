class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        long maxsum = 0;
        long currsum = 0;

        for(int i = 0; i < k; i++) {
            currsum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        if(map.size() == k) {
            maxsum = currsum;
        }

        for(int i = k; i < nums.length; i++) {

            int outgoing = nums[i-k];

            currsum -= outgoing;

            map.put(outgoing, map.get(outgoing) - 1);

            if(map.get(outgoing) == 0) {
                map.remove(outgoing);
            }

            int incoming = nums[i];

            currsum += incoming;

            map.put(incoming, map.getOrDefault(incoming, 0) + 1);

            if(map.size() == k) {
                maxsum = Math.max(maxsum, currsum);
            }
        }

        return maxsum;
    }
}