import java.util.*;
import java.io.*;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        int tc = Integer.parseInt(br.readLine());
        
        int t,s,n;
        BigInteger[][] dp;
        
        final int MAX = 50;
    
        dp = new BigInteger[MAX+1][MAX+1];
        
        for(int i = 0;i<=MAX;i++){
            Arrays.fill(dp[i],BigInteger.ZERO);
        }
        
        dp[0][0] = BigInteger.ONE;
        
        for(int i = 0;i<=MAX;i++){
            for(int j = 0;j<=MAX;j++){
                dp[i][j] = dp[i][j].add(i-1>=0?dp[i-1][j]:BigInteger.ZERO).add(j-1>=0?dp[i][j-1]:BigInteger.ZERO);
            }
        }
        
        BigInteger answer;
        
        int a;
        
        while(tc-- > 0){

            st = new StringTokenizer(br.readLine()," ");
            
            t = Integer.parseInt(st.nextToken());
            
            s = Integer.parseInt(st.nextToken());
            
            n = s/2;
            
            answer = BigInteger.ZERO;
            
            for(int b = 0;2*b<=n;b++){
                a = n-2*b;
                
                if(a<=b){
                    answer = answer.add(dp[a][b].multiply(dp[a][b]));
                }
            }
            
            sb.append(t).append(" ").append(answer.toString()).append("\n");
        }
        
        System.out.print(sb.toString());
   }
}