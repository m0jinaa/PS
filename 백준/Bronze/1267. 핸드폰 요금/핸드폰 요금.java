import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        int n = Integer.parseInt(br.readLine());
        
        int m = 0;
        int y = 0;
        
        int t;
        
        st = new StringTokenizer(br.readLine()," ");
        
        for(int i = 0;i<n;i++){
            t = Integer.parseInt(st.nextToken());    
        
            m+=15*(int)Math.ceil((t+1)*1.0/60);
            y+=10*(int)Math.ceil((t+1)*1.0/30);
        }
        
        if(m<y){
            sb.append("M ").append(m).append("\n");
        }
        else if(m>y){
            sb.append("Y ").append(y).append("\n");
        }
        else{
            sb.append("Y M ").append(m).append("\n");
        }
        
        System.out.print(sb.toString());
	}
}