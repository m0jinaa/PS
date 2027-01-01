import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int tc = Integer.parseInt(br.readLine());
		
		int n;
		char[] name;
		
		int[] count = new int[26];
		
		boolean possible;
		
		while(tc-->0){
		    Arrays.fill(count,0);
		    
		    possible = true;
		    
		    n = Integer.parseInt(br.readLine());
		    
		    st = new StringTokenizer(br.readLine()," ");
		    
		    name = st.nextToken().toCharArray();
		    
		    for(char c : name){
		        count[c-'a']++;
		    }
		    
		    name = st.nextToken().toCharArray();
		    
		    for(char c : name){
		        count[c-'a']--;
		        
		        if(count[c-'a'] == -1){
		            possible = false;
		            break;
		        }
		    }
		    
		    sb.append(possible?"YES\n":"NO\n");
		}
		
		System.out.print(sb.toString());
	}
}