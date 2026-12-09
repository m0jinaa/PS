import java.util.*;

class Solution {
    int MOD = 20170805;
    public int solution(int n, int m, int[][] cityMap) {
        int[][][] dp = new int[n][m][2];
        
        dp[0][0][0] = 1;
        
        final int MOD = 20170805;
        
        // [x][y][0] => 가로방향으로 (x,y) 도착
        // [x][y][1] => 세로방향으로 (x,y) 도착
        
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(dp[i][j][0] != 0){
                    if(i+1<n && cityMap[i+1][j] != 1){
                        dp[i+1][j][0] = (dp[i+1][j][0]+dp[i][j][0])%MOD;
                    }
                    
                    if(cityMap[i][j] != 2 && j+1<m && cityMap[i][j+1] != 1){
                        dp[i][j+1][1] = (dp[i][j+1][1]+dp[i][j][0])%MOD;
                    }
                }
                
                if(dp[i][j][1] != 0){
                    if(cityMap[i][j] != 2 && i+1<n && cityMap[i+1][j] != 1){
                        dp[i+1][j][0] = (dp[i+1][j][0]+dp[i][j][1])%MOD;
                    }
                    
                    if(j+1<m && cityMap[i][j+1] != 1){
                        dp[i][j+1][1] = (dp[i][j+1][1]+dp[i][j][1])%MOD;
                    }
                }
            }
        }
        
        int answer = (dp[n-1][m-1][0]+dp[n-1][m-1][1])%MOD;
        
        return answer;
    }
}