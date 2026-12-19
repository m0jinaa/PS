import java.util.*;

class Solution {
    public int solution(int n) {
        int[][] dp = new int[n+1][n+1];
        
        Arrays.fill(dp[0],1);
        
        for(int i = 1;i<=n;i++){
            for(int j = i;j<=n;j++){
                dp[i][j] = dp[i-1][j]+dp[i][j-1];
            }
        }
        
        return dp[n][n];
    }
}