import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        final int INF = 1_000_000_009;
        
        st = new StringTokenizer(br.readLine()," ");
        
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        
        long[][][] dp = new long[k+1][n+1][n+1];
        
        int[] D = new int[n+1];
        
        for(int i = 1;i<=n;i++){
            D[i] = Integer.parseInt(br.readLine());
        }
        
        Arrays.sort(D);
        
        dp[0][0][0] = 1L;
        
        int limit;
        
        for(int i = 0;i<k;i++){
            for(int a = 0;a<n;a++){
                for(int b = 0;b<n;b++){
                    if(dp[i][a][b] == 0 || a > b){
                        continue;
                    }
                    
                    limit = (a == 0)?INF:(D[a]+D[b]);
                    
                    for(int c = b+1;c<=n;c++){
                        if(D[c]>limit){
                            break;
                        }
                        
                        dp[i+1][b][c] += dp[i][a][b];
                    }
                }
            }
        }
        
        long answer = 0;
        
        for(int i = 1;i<=n;i++){
            for(int j = i+1;j<=n;j++){
                answer+=dp[k][i][j];
            }
        }
        
        System.out.println(answer);
    }
}