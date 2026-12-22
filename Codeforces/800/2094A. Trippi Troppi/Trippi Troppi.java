import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    String w;
	    
	    while(tc-->0){
	        st = new StringTokenizer(br.readLine()," ");
	        
	        for(int i = 0;i<3;i++){
	            w = st.nextToken();
	            sb.append(w.charAt(0));
	        }
	        
	        sb.append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}