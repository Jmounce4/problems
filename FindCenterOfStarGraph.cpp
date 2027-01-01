class Solution {
public:
    int findCenter(vector<vector<int>>& edges) {

        int ans = 0;
        
        for(int i = 0; i < edges.size()+1; i++){

            if (edges[0][0] == edges[1][0]){
                ans = edges[0][0];
            }

            if (edges[0][0] == edges[1][1]){
                ans = edges[0][0];
            }

            if (edges[0][1] == edges[1][0]){
                ans = edges[0][1];
            }

            if (edges[0][1] == edges[1][1]){
                ans = edges[0][1];
            }


        }
        return ans;
        
    }
};
