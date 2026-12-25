class Solution {
public:
    vector<int> smallerNumbersThanCurrent(vector<int>& nums) {

        std::vector<int> ans(nums.size());

        for (int i = 0; i < nums.size(); i++){

            int lessCount = 0;


            for(int j = 0; j < nums.size(); j++){

                if (nums[i] > nums[j]){
                    lessCount += 1;


                }




            }

            ans[i] = lessCount;
        }

        return ans;

        
    }
};
