import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int n;
	    char[][] light;
	    
	    boolean equal;
	    
	    while(tc-->0){
	        n = Integer.parseInt(br.readLine());
	        
	        light = new char[2][];
	        
	        light[0] = br.readLine().toCharArray();
	        light[1] = br.readLine().toCharArray();
	        
	        equal = true;
	        
	        for(int i = 0;i<n;i++){
	            if(light[0][i] == light[1][i]){
	                continue;
	            }
	            if(light[0][i] == 'R' || light[1][i] == 'R'){
	                equal = false;
	                break;
	            }
	        }
	        
	        sb.append(equal?"YES\n":"NO\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}