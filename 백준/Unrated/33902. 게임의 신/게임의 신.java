import java.util.*;
import java.io.*;

public class Main {
    static final int MAX = 1000;
    static int[][] dp;
    
    static int getGCD(int x, int y){
        int t;
        
        while(y>0){
            t = x%y;
            x = y;
            y = t;
        }
        
        return x;
    }
    
    static int getWinner(int x, int y){
        if(dp[x][y] != -1){
            return dp[x][y];
        }
        else if(x == y){
            return dp[x][y] = 1;
        }
        
        int ret;
        
        for(int i = x+1;i<=y;i++){
            if(getGCD(i,x) != 1){
                continue;
            }
            
            ret = getWinner(i,y);
            
            if(ret == 1){
                return dp[x][y] = 0;
            }
        }
        
        return dp[x][y] = 1;
    }
    
	public static void main(String[] args) throws Exception{
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    
	    int x,y;
	    
	    dp = new int[MAX+1][MAX+1];
	    
	    for(int i = 0;i<=MAX;i++){
	        Arrays.fill(dp[i],-1);
	    }
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    x = Integer.parseInt(st.nextToken());
	    y = Integer.parseInt(st.nextToken());
	
	    int answer = getWinner(x,y);
	    
	    System.out.println(answer == 0?"khj20006":"putdata");
	}
}