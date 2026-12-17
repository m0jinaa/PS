import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
        
        int R = 5;
        
        int answer;
        
        // 인접하지 않게 놓는 방법
        int[] P = new int[]{0,1,2,4,5,8,9,10,16,17,18,20,21};
        
        int M = 13;
        
        int[][] map;
        int[][] profit, dp;
        
        int n;
        
	    while(tc-- > 0){
            
	        n = Integer.parseInt(br.readLine());
	        
	        map = new int [R][n];
	        
	        profit = new int[n][M];
	        
	        for(int i = 0;i<R;i++){
	            st = new StringTokenizer(br.readLine()," ");
	            
	            for(int j = 0;j<n;j++){
	                map[i][j] = Integer.parseInt(st.nextToken());
	                for(int p = 0;p<M;p++){
	                    if(((1<<i) & P[p]) == 0){
	                        continue;
	                    }
	                    profit[j][p]+=map[i][j];
	                }
	            }
	        }
	        
	        dp = new int[n][M];
	        dp[0] = profit[0];
	        
	        for(int i = 1;i<n;i++){
	            for(int j = 0;j<M;j++){
	                for(int p = 0;p<M;p++){
	                    if((P[p]&P[j]) != 0){
	                        continue;
	                    }
	                    dp[i][j] = Math.max(dp[i][j],dp[i-1][p]+profit[i][j]);
	                }
	            }
	        }
            
	        answer = 0;
	        
	        for(int i = 0;i<M;i++){
	            answer = Math.max(answer,dp[n-1][i]);
	        }
	        
	        sb.append(answer).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}