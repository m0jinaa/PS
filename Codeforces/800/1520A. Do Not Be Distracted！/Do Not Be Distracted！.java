import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int n;
	    char[] timeline;
	    boolean[] task;
	    
	    char bef;
	    String answer;
	    
	    while(tc-->0){
	        n = Integer.parseInt(br.readLine());
	        
	        timeline = br.readLine().toCharArray();
	        
	        task = new boolean[26];
	        
	        bef = ' ';
	        
	        answer = "YES\n";
	        
	        for(char c : timeline){
	            if(bef == c){
	                continue;
	            }
	            else if(task[c-'A']){
	                answer = "NO\n";
	            }
	            else{
	                task[c-'A'] = true;
	                bef = c;
	            }
	        }
	        
	        sb.append(answer);
	    }
	    
	    System.out.print(sb.toString());
	}
}