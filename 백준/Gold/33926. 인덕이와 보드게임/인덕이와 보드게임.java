import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    
	    final long INF = 1_000_000_000_000_000_007L;
	    st = new StringTokenizer(br.readLine()," ");
	    
	    int n = Integer.parseInt(st.nextToken());
	    int m = Integer.parseInt(st.nextToken());
	    
	    
	    long[][][] dp = new long[n+1][m+1][2];
	    
	    long[][] board = new long[n+1][m+1];
	    int[][] color = new int[n+1][m+1];
	    
	    for(int i = 2;i<=n;i++){
	        dp[i][0][0] = -INF;
	        dp[i][0][1] = INF;
	    }
	    
	    for(int i = 2;i<=m;i++){
	        dp[0][i][0] = -INF;
	        dp[0][i][1] = INF;
	    }
	    
	    for(int i = 1;i<=n;i++){
	        st = new StringTokenizer(br.readLine()," ");
	        for(int j = 1;j<=m;j++){
	            board[i][j] = Integer.parseInt(st.nextToken());
	            dp[i][j][0] = -INF;
	            dp[i][j][1] = INF;
	        }
	    }
	    
	    for(int i = 1;i<=n;i++){
	        st = new StringTokenizer(br.readLine()," ");
	        for(int j = 1;j<=m;j++){
	            color[i][j] = Integer.parseInt(st.nextToken());
	        }
	    }     
        
        long v;
        
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=m;j++){
                if(color[i][j] == 0){
                    dp[i][j][0] = Math.max(dp[i-1][j][0],dp[i][j-1][0])+board[i][j];
                    dp[i][j][1] = Math.min(dp[i-1][j][1],dp[i][j-1][1])+board[i][j];
                }
                else{
                    dp[i][j][0] = -(Math.min(dp[i-1][j][1],dp[i][j-1][1])+board[i][j]);
                    dp[i][j][1] = -(Math.max(dp[i-1][j][0],dp[i][j-1][0])+board[i][j]);
                }
            }
        }	    
        
        System.out.println(dp[n][m][0]);
	}
}