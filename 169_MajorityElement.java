class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> numTrack = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            if(numTrack.containsKey(nums[i])){
                numTrack.merge(nums[i], 1, Integer::sum);
            }
            else{
                numTrack.put(nums[i], 1);
            }
        }


        int maxValue = Collections.max(numTrack.entrySet(), Map.Entry.comparingByValue()).getKey();
        return maxValue;

    }
}
