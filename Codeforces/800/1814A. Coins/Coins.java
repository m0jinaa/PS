import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    long n,k;
	    
	    while(tc-->0){
	        st = new StringTokenizer(br.readLine()," ");
	        
	        n = Long.parseLong(st.nextToken());
	        k = Long.parseLong(st.nextToken());
	        
	        if(n%2 == 0){
	            sb.append("YES\n");
	        }
	        else if(k%2 == 0){
	            sb.append("NO\n");
	        }
	        else if(n<k){
	            sb.append("NO\n");
	        }
	        else{
	            sb.append("YES\n");
	        }
	    }
	    
	    System.out.print(sb.toString());
	}
}