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

        int[][] dp = new int[n+1][m+1];

        Arrays.fill(dp[0],-1);
        
        int[] opponents = new int[n+1];
        
        st = new StringTokenizer(br.readLine()," ");
        
        for(int i = 1;i<=n;i++){
            Arrays.fill(dp[i],-1);
            opponents[i] = Integer.parseInt(st.nextToken());
        }

        dp[0][0] = 0;

        int nx;

        for(int i = 0;i<n;i++){
            for(int j = 0;j<=m;j++){
                if(dp[i][j] == -1){
                    continue;
                }

                if(j<m){
                    // charge
                    dp[i+1][j+1] = Math.max(dp[i+1][j+1],dp[i][j]);
                }
                else{
                    // attack
                    dp[i+1][1] = Math.max(dp[i+1][1],dp[i][j]+opponents[i+1]);

                    // wait
                    dp[i+1][j] = Math.max(dp[i+1][j],dp[i][j]);
                }
            }
        }
        
        int max = 0;

        for(int i = 0;i<=m;i++){
            max = Math.max(max,dp[n][i]);
        }

        System.out.println(max);
    }
}