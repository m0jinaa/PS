import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        final int MAX = 1000;
        
        int[][] dp = new int[n+1][MAX+1];

        int c;

        int[] box;
        
        for(int i = 1;i<=n;i++){
            
            st = new StringTokenizer(br.readLine()," ");
            
            c = Integer.parseInt(st.nextToken());

            box = new int[c];

            for(int j = 0;j<c;j++){
                box[j] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(box);
            dp[i] = dp[i-1].clone();
            
            for(int j = c-1;j>=0;j--){
                for(int k = 0;k<=box[j];k++){
                    dp[i][box[j]] = Math.max(dp[i][box[j]],dp[i-1][k]+box[j]);
                }
            }
        } 

        int answer = 0;
        
        for(int i = 0;i<=MAX;i++){
            answer = Math.max(dp[n][i],answer);    
        }

        System.out.println(answer);
    }
}