import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int n;
	    
	    int c;
	    
	    while(tc-->0){
	        n = Integer.parseInt(br.readLine());
	        c = 0;
	        
	        c += n/4;
	        n%=4;
	        
	        c += n/2;
	        
	        sb.append(c).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}