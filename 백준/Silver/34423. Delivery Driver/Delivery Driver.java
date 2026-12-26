import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        st = new StringTokenizer(br.readLine()," ");
        
        int[][] cost = new int[3][3];
        
        cost[0][1] = cost[1][0] = Integer.parseInt(st.nextToken());
        cost[0][2] = cost[2][0] = Integer.parseInt(st.nextToken());
        cost[1][2] = cost[2][1] = Integer.parseInt(st.nextToken());
        
        int n = Integer.parseInt(br.readLine());
        
        int[][] profit = new int[n][3];
        
        for(int i = 0;i<3;i++){
            st = new StringTokenizer(br.readLine()," ");
            
            for(int j = 0;j<n;j++){
                profit[j][i] = Integer.parseInt(st.nextToken());
            }
        }
        
        int[][] dp = new int[n][3];
        
        dp[0] = profit[0];
        
        for(int i = 0;i+1<n;i++){
            for(int j = 0;j<3;j++){
                for(int k = 0;k<3;k++){
                    dp[i+1][k] = Math.max(dp[i+1][k],dp[i][j]+profit[i+1][k]-cost[j][k]);
                }
            }
        }
        
        int answer = 0;
        
        for(int i = 0;i<3;i++){
            answer = Math.max(answer,dp[n-1][i]);
        }
        
        System.out.println(answer);
	}
}