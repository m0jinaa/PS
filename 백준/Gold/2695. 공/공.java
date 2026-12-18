import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    final int MAX_B = 50;
	    final int MAX_M = 1000;
	    
	    // 전처리
	    int[][] dp = new int[MAX_B+1][MAX_M+1];
        
        for(int i = 1;i<=MAX_M;i++){
            dp[1][i] = i;
        }
        
        for(int i = 1;i<=MAX_B;i++){
            dp[i][1] = 1;
        }
        
        for(int i = 2;i<=MAX_B;i++){
            for(int j = 2;j<=MAX_M;j++){
                dp[i][j] = j;
                for(int k = 1;k<=j;k++){
                    //dp[i][j-k] -> k층에서 던졌을 때 안깨지는 경우
                    //dp[i-1][k-1] -> k층에서 던졌을 때 깨지는 경우
                    dp[i][j] = Math.min(dp[i][j],Math.max(dp[i][j-k],dp[i-1][k-1])+1);
                }
            }
        }
        
        int tc = Integer.parseInt(br.readLine());
        
        int b,m;
        
        while(tc-- > 0){
            st = new StringTokenizer(br.readLine()," ");
        
            b = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());
        
            sb.append(dp[b][m]).append("\n");
        }
        
        System.out.print(sb.toString());
	}
}