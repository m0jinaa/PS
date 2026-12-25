import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int tc = Integer.parseInt(br.readLine());
        
        int n,x,v;
        int answer;
        int maxV;
        
        while(tc-->0){
            n = Integer.parseInt(br.readLine());
            
            answer = 0;
            maxV = 0;
            
            for(int i = 2;i<=n;i++){
                x = n/i;
                
                v = i*(1+x)*x/2;
                
                if(maxV<v){
                    answer = i;
                    maxV = v;
                }
            }
            
            sb.append(answer).append("\n");
        }
        
        System.out.print(sb.toString());
	}
}