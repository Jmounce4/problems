class Solution {
public:
    vector<string> buildArray(vector<int>& target, int n) {

        vector<string> ans;
        int counter = 0;
        
        for (int i = 1; i <= n && counter < target.size(); i++) {
            ans.push_back("Push");
            if (target[counter] == i) {
                counter++;
            } else {
                ans.push_back("Pop");
            }
        }
        
        return ans;
    }
};
