class Solution {
    public int fib(int n) {
        Integer[] dp = new Integer[n+1];
        return solve(n, dp);
    }

    public int solve(int n, Integer[] dp){
        //Base Case
        if(n<=1) return n;

        //If that number already exists in the dp array
        if(dp[n] != null) return dp[n];

        //Calculate STORE, return what was asked 
        return dp[n] = solve(n-1, dp) + solve(n-2, dp);
    }
}