import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine()," ");

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] E = new int[n + 1];
        int[] A = new int[m + 1];

        for(int i = 1; i <= n; i++){
            E[i] = Integer.parseInt(br.readLine());
        }

        for(int i = 1; i <= m; i++){
            A[i] = Integer.parseInt(br.readLine());
        }

        int[][] dp = new int[n + 1][m + 1];
        int d;
        int score;
        
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= m; j++){
                d = Math.abs(E[i] - A[j]);

                if(d <= 15){
                    score = 7;
                }
                else if(d <= 23){
                    score = 6;
                }
                else if(d <= 43){
                    score = 4;
                }
                else if(d <= 102){
                    score = 2;
                }
                else{
                    score = 0;
                }
                
                dp[i][j] = Math.max(dp[i - 1][j], Math.max(dp[i][j - 1], dp[i - 1][j - 1] + score));
            }
        }

        System.out.println(dp[n][m]);
    }
}