import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int a,b,c;
	    
	    while(tc-->0){
            
            st = new StringTokenizer(br.readLine()," ");
            
	        a = Integer.parseInt(st.nextToken());
	        b = Integer.parseInt(st.nextToken());
	        
	        if(a<b){
	            a*=2;
	        }
	        else{
	            b*=2;
	        }
	        
	        c = Math.max(a,b);
	        
	        sb.append(c*c).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}