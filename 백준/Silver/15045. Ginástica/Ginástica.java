import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    int t = Integer.parseInt(st.nextToken());
	    int s = Integer.parseInt(st.nextToken());
	    int e = Integer.parseInt(st.nextToken());
	    
	    int n = e-s+1;
	    
	    final int MOD = 1_000_000_007;
	    
	    int[][] dp = new int[t][n];
	    
	    Arrays.fill(dp[0],1);
	    
	    for(int i = 0;i+1<t;i++){
	        for(int j = 0;j<n;j++){
	        
	            if(j>0){
	                dp[i+1][j-1] = (dp[i+1][j-1]+dp[i][j])%MOD;
	            }
	            
	            if(j+1<n){
	                dp[i+1][j+1] = (dp[i+1][j+1]+dp[i][j])%MOD;
	            }
	        }
	    }
	    
	    int answer = 0;
	    
	    for(int i = 0;i<n;i++){
	        answer = (answer+dp[t-1][i])%MOD;
	    }

	    System.out.println(answer);
        	    
	}
}