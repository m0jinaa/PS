import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        final int INF = 1_000_000_007;
        
        int tc = Integer.parseInt(br.readLine());

        int n;

        int[][] dp;
        int[] notes;
        int answer;
        
        for(int t = 1;t<=tc;t++){
            n = Integer.parseInt(br.readLine());

            notes = new int[n];
            dp = new int[n][4];

            st = new StringTokenizer(br.readLine()," ");

            for(int i = 0;i<n;i++){
                notes[i] = Integer.parseInt(st.nextToken());
                Arrays.fill(dp[i], INF);
            }
            
            Arrays.fill(dp[0],0);

            for(int i = 0;i+1<n;i++){
                for(int j = 0;j<4;j++){
                    if(dp[i][j] == INF){
                        continue;
                    }

                    if(notes[i]<notes[i+1]){
                        for(int k = j+1;k<4;k++){
                            dp[i+1][k] = Math.min(dp[i+1][k],dp[i][j]);
                        }
                        
                        if(j == 3){
                            for(int k = 0;k<4;k++){
                                dp[i+1][k] = Math.min(dp[i+1][k],dp[i][j]+1);
                            }
                        }
                    }else if(notes[i]>notes[i+1]){ 
                        for(int k = j-1;k>=0;k--){
                            dp[i+1][k] = Math.min(dp[i+1][k],dp[i][j]);
                        }
                        
                        if(j == 0){
                            for(int k = 0;k<4;k++){
                                dp[i+1][k] = Math.min(dp[i+1][k],dp[i][j]+1);
                            }
                        }
                    }
                    else{
                        dp[i+1][j] = Math.min(dp[i+1][j],dp[i][j]);
                    }
                }
            }
            
            answer = INF;
            
            for(int i = 0;i<4;i++){
                answer = Math.min(answer,dp[n-1][i]);
            }
            
            sb.append("Case #").append(t).append(": ").append(answer).append("\n");
        }
        
        System.out.print(sb.toString());
    }
}