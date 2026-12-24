import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    int n = Integer.parseInt(st.nextToken());
	    int m = Integer.parseInt(st.nextToken());
	    
	    int[][] map = new int[n][m];
	    int[][] dp = new int[n][m];
	    
	    for(int i = 0;i<n;i++){
	        st = new StringTokenizer(br.readLine()," ");
	        
	        for(int j = 0;j<m;j++){
	            map[i][j] = Integer.parseInt(st.nextToken());
	        }
	    }
	    
	    int[] dx = new int[]{-1,0,1};
	    dp[0] = map[0];
	    
	    int nx;
	    
	    for(int i = 0;i+1<n;i++){
	        for(int j = 0;j<m;j++){
	            for(int k = 0;k<3;k++){
	                nx = j+dx[k];
	                
	                if(nx<0 || nx>=m){
	                    continue;
	                }
	                dp[i+1][nx] = Math.max(dp[i+1][nx],dp[i][j]+map[i+1][nx]);
	            }
	        }
	    }
	    
	    int max = 0;
	    
	    for(int i = 0;i<m;i++){
	        max = Math.max(max,dp[n-1][i]);
	    }
	    
	    System.out.println(max);
	}
}