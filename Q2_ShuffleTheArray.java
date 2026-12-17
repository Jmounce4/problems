class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[n*2];
        int counter = 0;
        for(int i = 0; i < 2*n; i+=2){
            ans[i] = nums[counter];
            
            ans[i+1] = nums[n+counter];
           
            counter++;

        }

        return ans;
        
    }
