import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        final int INF = 1_000_000_007;
        
        int n = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine()," ");

        int[] mountain = new int[n];

        for(int i = 0;i<n;i++){
            mountain[i] = Integer.parseInt(st.nextToken());
        }

        int[][] dp = new int[n][n+1];

        sb.append("0");

        int min;
        
        for(int i = 2;i<=n;i++){
            min = INF;
            for(int j = 0;j+i<=n;j++){
                dp[j][i] = dp[j+1][i-2]+Math.abs(mountain[j]-mountain[j+i-1]);
                min = Math.min(min,dp[j][i]);
            }

            sb.append(" ").append(min);
        }

        System.out.println(sb.toString());
    }
}