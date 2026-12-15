import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    int n;
	    int[] A;
	    int cnt;
	    int c;
	    
	    while(tc-->0){
	        n = Integer.parseInt(br.readLine());
            A = new int[n];
	        cnt = 0;
	        
	        st = new StringTokenizer(br.readLine()," ");
	        
	        for(int i = 0;i<n;i++){
	            A[i] = Integer.parseInt(st.nextToken());
	        
	            if(A[i] == 2){
	                cnt++;
	            }
	        }
	        
	        
	        if(cnt % 2 == 0){
	            cnt/=2;
	            
	            for(int i = 0;i<n;i++){
	                if(A[i] ==2){
	                    cnt--;
	                }
	                
	                if(cnt == 0){
	                    sb.append(i+1).append("\n");
	                    break;
	                }
	            }
	        }
	        else{
	            sb.append("-1\n");
	        }
	    }
	    
	    System.out.print(sb.toString());
	}
}