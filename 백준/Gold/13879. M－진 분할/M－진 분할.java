import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int t, m, n, x;
	    
	    int[] dp;
	    
	    while(tc-- > 0){
	        st = new StringTokenizer(br.readLine()," ");
            
            t = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());
            n = Integer.parseInt(st.nextToken());
            
            dp = new int[n+1];
            
            dp[0] = 1;
            
            Arrays.fill(dp,1);
            x = m;
            
            while(x<=n){
                for(int i = x;i<=n;i++){
                    dp[i] +=dp[i-x];
                }
                
                x*=m;
            }
            
            sb.append(t).append(" ").append(dp[n]).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}