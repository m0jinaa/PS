import java.util.*;
import java.io.*;

public class Main {
    static final int INF = -2_000_000_007;
    static int[][] dp;
    static int[] A,B;

    static int getMax(int s, int e){
        if(dp[s][e] != INF){
            return dp[s][e];
        }
        else if(s == e){
            return A[s]*B[s];
        }
        else if(e-s == 1){
            return A[s]*B[e]+A[e]*B[s];
        }

        int max = getMax(s+1,e-1)+A[s]*B[e]+A[e]*B[s];

        return dp[s][e] = max;
    }
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());
        
        A = new int[n];
        B = new int[n];

        st = new StringTokenizer(br.readLine()," ");

        for(int i = 0;i<n;i++){
            A[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine()," ");

        for(int i = 0;i<n;i++){
            B[i] = Integer.parseInt(st.nextToken());
        }
        
        dp = new int[n][n];
        
        for(int i = 0; i<n;i++){
            Arrays.fill(dp[i],INF);
        }

        int answer = INF;
        
        int s = -1;
        int e = -1;

        int ret;
        
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n;j++){
                if(i>j){
                    continue;
                }
                
                ret = dp[i][j] == INF?getMax(i,j):dp[i][j];

                if(answer<ret){
                    answer = ret;
                    s = i;
                    e = j;
                }
            }
        }

        int front = s;
        int back = n-1-e;

        sb.append(front).append(" ").append(back).append("\n");
        
        sb.append(answer).append("\n");
        
        System.out.print(sb.toString());
    }
}