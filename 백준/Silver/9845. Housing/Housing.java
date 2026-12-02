import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[] dp = new int[n+1];

        dp[0] = 1;

        for(int i = 5;i<=n;i++){
            for(int j = 0;j+i<=n;j++){
                if(dp[j] == 0){
                    continue;
                }
                dp[i+j]+=dp[j];
            }
        }

        System.out.print(dp[n]);
    }
}