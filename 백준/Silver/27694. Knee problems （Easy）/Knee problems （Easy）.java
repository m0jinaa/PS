import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringBuilder sb = new StringBuilder();
	    
	    final int MOD = 1_000_000_009;
	    final int MAX = 100_000;
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int n;
	    
	    long answer;
	    
	    //init
	    long[] wayUp = new long[MAX+1];
	    long[] wayDown = new long[MAX+1];
	    
	    wayUp[0] = wayDown[0] = 1L;
	    
	    for(int i = 0;i<MAX;i++){
	        
	        for(int j = 1;j<3;j++){
	            if(i+j>MAX){
	                break;
	            }
	            wayUp[i+j] = (wayUp[i+j]+wayUp[i])%MOD;
	        }
	        
	        for(int j = 1;j<5;j++){
	            if(i+j>MAX){
	                break;
	            }
	            
	            wayDown[i+j] = (wayDown[i+j]+wayDown[i])%MOD;
	        }
	    }
	    
	    while(tc-->0){
	        br.readLine();
	        
	        n = Integer.parseInt(br.readLine());
	        
	        answer = (wayUp[n]*wayDown[n])%MOD;
	        
	        sb.append(answer).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}