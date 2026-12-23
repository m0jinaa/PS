import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int d,r,m;

	    boolean equal;
	    
	    int[][] dp;
	    
	    int newborn;
	    int total;
	    
	    for(int t = 1;t<=tc;t++){
	        st = new StringTokenizer(br.readLine()," ");
	        
	        d = Integer.parseInt(st.nextToken());
	        r = Integer.parseInt(st.nextToken());
	        m = Integer.parseInt(st.nextToken());
	        
	        dp = new int[m+1][d];
	        
	        dp[1][0] = 1;
	        
	        for(int i = 1;i<m;i++){
	            newborn = 0;
	            for(int j = d-1;j>=0;j--){
	                if(j+1<d){
    	                dp[i+1][j+1] = dp[i][j];
	                }
	                
	                if(j<r && j>0){
	                    newborn += dp[i][j];
	                }
	            }
	            dp[i+1][0] = newborn;
	        }
	        
	        total = 0;
	        
	        for(int i = 0;i<d;i++){
	            total+=dp[m][i];
	        }
	        
	        sb.append("Case #").append(t).append(": ").append(total).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}