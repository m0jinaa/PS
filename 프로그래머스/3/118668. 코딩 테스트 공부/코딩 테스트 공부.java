import java.util.*;

class Solution {
    public int solution(int alp, int cop, int[][] problems) {
        final int INF = 1_000_000_007;
        
        int a,b,c,d,e;
        
        int MAX_A = 0;
        int MAX_B = 0;
        
        for(int[] problem : problems){
            MAX_A = Math.max(MAX_A,problem[0]);
            MAX_B = Math.max(MAX_B,problem[1]);
        }
        
        int sa = Math.min(alp,MAX_A);
        int sb = Math.min(cop,MAX_B);
        
        int[][] dp = new int[MAX_A+1][MAX_B+1];
            
        for(int i = 0;i<=MAX_A;i++){
            Arrays.fill(dp[i],INF);
        }
        
        dp[sa][sb] = 0;
        
        int na,nb;
        
        for(int i = sa;i<=MAX_A;i++){
            for(int j = sb;j<=MAX_B;j++){
                
                if(dp[i][j] == INF){
                    continue;
                }
                
                //문제 풀어서 올리기
                for(int[] problem : problems){
                    a = problem[0];
                    b = problem[1];
                    c = problem[2];
                    d = problem[3];
                    e = problem[4];
                    
                    if(i<a || j<b){
                        continue;
                    }
                    
                    na = Math.min(MAX_A,i+c);
                    nb = Math.min(MAX_B,j+d);
                                        
                    dp[na][nb] = Math.min(dp[na][nb],dp[i][j]+e);
                }
                
                //공부해서 올리기
                na = Math.min(MAX_A,i+1);
                nb = Math.min(MAX_B,j+1);
                
                dp[na][j] = Math.min(dp[na][j],dp[i][j]+1);
                dp[i][nb] = Math.min(dp[i][nb],dp[i][j]+1);
            }
        }
                
        return dp[MAX_A][MAX_B];
    }
}