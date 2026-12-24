import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int[] cnt;
	    int n,x;
	    int answer;
	    
	    while(tc-->0){
	        n = Integer.parseInt(br.readLine());
	        
	        cnt = new int[n+1];
	        
	        st = new StringTokenizer(br.readLine()," ");
	        
	        answer = -1;
	        
	        for(int i = 0;i<n;i++){
	            x = Integer.parseInt(st.nextToken());
	            cnt[x]++;
	            
	            if(cnt[x] == 3){
	                answer = x;
	            }
	        }
	        
	        sb.append(answer).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}