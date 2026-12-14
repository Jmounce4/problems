class Solution {
    public int climbStairs(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        int[] calc = new int[n+1];
        calc[0] = 1;
        calc[1] = 1;

        for(int i = 2; i <=n; i++){
            calc[i] = calc[i-1] + calc[i-2];
        }

        return calc[n];
    }
}
