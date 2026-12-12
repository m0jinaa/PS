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
        
        int x;
        
        while(tc-->0){
            n = Integer.parseInt(br.readLine());
            
            A = new int[n];
            
            st = new StringTokenizer(br.readLine()," ");
            
            for(int i = 0;i<n;i++){
                A[i] = Integer.parseInt(st.nextToken());
            }
            
            Arrays.sort(A);
            
            if(A[0] == A[n-1]){
                sb.append("-1\n");
            }
            else{
                x = n-1;
                
                while(A[x] == A[n-1]){
                    x--;
                }
                
                sb.append(x+1).append(" ").append(n-x-1).append("\n");
                
                for(int i = 0;i<=x;i++){
                    sb.append(A[i]).append(i == x?"\n":" ");   
                }
                
                for(int i = x+1;i<n;i++){
                    sb.append(A[i]).append(i == n-1?"\n":" ");
                }
            }
        }
        
        System.out.print(sb.toString());
   }
}