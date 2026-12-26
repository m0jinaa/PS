import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        int tc = Integer.parseInt(br.readLine());
        
        int x;
        
        int first,second;
        int firstInd,secondInd;
        
        while(tc-->0){
            st = new StringTokenizer(br.readLine()," ");
            
            first = 0;
            second = 0;
            
            firstInd = -1;
            secondInd = -1;
            
            for(int i = 0;i<4;i++){
                x = Integer.parseInt(st.nextToken());
                
                if(first<x){
                    second = first;
                    secondInd = firstInd;
                    first = x;
                    firstInd = i;
                }
                else if(second<x){
                    second = x;
                    secondInd = i;
                }
            }    
            
            sb.append((firstInd/2) == (secondInd/2)?"NO\n":"YES\n");
        }
        
        System.out.print(sb.toString());
	}
}