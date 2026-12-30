import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int n;
	    long sum, sqrt;
	    
	    while(tc-->0){
	        n = Integer.parseInt(br.readLine());
	        
	        sum = Arrays.stream(br.readLine().split(" ")).mapToLong(Long::parseLong).sum();
	            
	        sqrt = (long)Math.sqrt(sum);
	        
	        
	        sb.append(sum == sqrt*sqrt?"YES\n":"NO\n");
	    }
	    
	    System.out.println(sb.toString());
	}
}