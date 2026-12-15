import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int n,x;
	    int min,max;
	    
        while(tc-->0){
	        n = Integer.parseInt(br.readLine());
	        
	        min = Integer.MAX_VALUE;
	        max = Integer.MIN_VALUE;
	        
	        st = new StringTokenizer(br.readLine()," ");
	        
	        while(n-->0){
	            x = Integer.parseInt(st.nextToken());    
	        
	            min = Math.min(min,x);
	            max = Math.max(max,x);
	        }
	        
	        sb.append(max-min).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}