import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        final long INF = Long.MAX_VALUE;
        
        int tc = Integer.parseInt(br.readLine());

        int n,k,nx;
        long a,b;
        int[] S;
        long[] dp;
        long cost;
        
        while(tc-- > 0){
            st = new StringTokenizer(br.readLine()," ");

            n = Integer.parseInt(st.nextToken());
            k = Integer.parseInt(st.nextToken());

            a = Long.parseLong(st.nextToken());
            b = Long.parseLong(st.nextToken());

            st = new StringTokenizer(br.readLine()," ");

            S = new int[n];

            for(int i = 0;i<n;i++){
                S[i] = Integer.parseInt(st.nextToken());
            }

            dp = new long[k+1];
            
            Arrays.fill(dp, INF);

            dp[0] = 0;

            for(int i = 0;i<n;i++){
                for(int j = k-1;j>=0;j--){
                    if(dp[j] == INF){
                        continue;
                    }

                    nx = Math.min(j+S[i],k);
                    
                    if(S[i] == 1){
                        cost = 0;
                    }  
                    else{
                        cost = a*(S[i]-1)*(S[i]-1)+b;
                    }
                    
                    dp[nx] = Math.min(dp[nx],dp[j]+cost);
                }
            }

            sb.append(dp[k]).append("\n");
        }

        System.out.print(sb.toString());
    }
}