import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    
	    final int INF = 1_000_000_007;
	    int answer = INF;
	    
	    int n = Integer.parseInt(br.readLine());
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    int x;
	    
	    while(n-->0){
	        x = Integer.parseInt(st.nextToken());
	        
	        answer = Math.min(answer,Math.abs(x));
	    }
	    
	    System.out.println(answer);
	}
}