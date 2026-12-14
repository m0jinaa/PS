import java.util.*;
import java.io.*;

public class Main {
    static final int MOD = 1_000_000_007;
    
    static int n,MAX;
    static char[] S;
    static long[][][][] dp;
    
    public static long getCnt(int x, int p, int a, int b){
        if(x == n){
            return (p == 0 && a == 0 && b == 0)?1:0;
        }
        else if(dp[x][p][a][b] != -1){
            return dp[x][p][a][b];
        }

        long ret = getCnt(x+1,p,a,b);
        
        if(S[x] == 'a'){
            if(p == 0 && a+1<=MAX){
                ret = (ret+getCnt(x+1,p,a+1,0))%MOD;
            }
        }else if(S[x] == 'b'){
            if(p == 0 && a > 0){
                ret = (ret+getCnt(x+1,p+1,a,1))%MOD;
            }
            else if(p == 1 && b+1<=MAX){
                ret = (ret+getCnt(x+1,p,a,b+1))%MOD;
            }
        }else if(S[x] == 'c'){
            if(p == 1 && a > 0){
                ret = (ret+getCnt(x+1,p+1,a-1,b))%MOD;
            }
            else if(p == 2 && a>0){
                ret = (ret+getCnt(x+1,p,a-1,b))%MOD;
            }
        }else if(S[x] == 'd'){
            if(p == 2 && a == 0 && b>0){
                ret = (ret+getCnt(x+1, (b-1 == 0)?0:(p+1),a,b-1))%MOD;
            }
            else if(p == 3 && b>0){
                ret = (ret+getCnt(x+1,(b-1 == 0)?0:p,a,b-1))%MOD;
            }
        }
        
        return dp[x][p][a][b] = ret;
    }
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		
		int tc = Integer.parseInt(br.readLine());
		long answer;
		
		for(int t = 1;t<=tc;t++){
	        S = br.readLine().toCharArray();
	        
	        n = S.length;
	        MAX = n/4+1;
	        
	        dp = new long[n+1][4][MAX+1][MAX+1];
	        
	        for(int i = 0;i<=n;i++){
	            for(int j = 0;j<4;j++){
	                for(int k = 0;k<=MAX;k++){
	                    Arrays.fill(dp[i][j][k], -1);
	                }
	            }
	        }
	        
	        answer = (getCnt(0,0,0,0)-1+MOD) % MOD;
	        
	        sb.append("Case #").append(t).append(": ").append(answer).append("\n");
		}
		
		System.out.print(sb.toString());
	}
}