class Solution {
    public int[] findErrorNums(int[] nums) {
        int current = 1;
        int[] ans = new int[]{1,1};

        Arrays.sort(nums);
        
        if(nums.length == 2){
            if (nums[0] == 1){
                ans[0] = 1;
                ans[1] = 2;
            } else{
                ans[0] = 2;
                ans[1] = 1;
            }
            return ans;
        }
                
        
        //int counter = 0;
        for (int i = 0; i < nums.length-1; i++){

            if (nums[i] == nums[i+1]){
                ans[0] = nums[i];

            }

            if(nums[i] == nums[i+1]-2){
                ans[1] = nums[i]+1;
            }

            if(i == nums.length-2 && ans[1] == 1 && nums[0] == 1){
                ans[1] = nums.length;
            }

        }

        return ans;
        
    }
}
