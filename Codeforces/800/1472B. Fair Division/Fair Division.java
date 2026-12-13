import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        int tc = Integer.parseInt(br.readLine());
        
        int n, x;
        int one;
        int two;
        int half;
        int total;
        
        while(tc-->0){
            n = Integer.parseInt(br.readLine());
        
            total = 0;
            one = 0;
            two = 0;
            
            st = new StringTokenizer(br.readLine()," ");
            
            for(int i = 0;i<n;i++){
                x = Integer.parseInt(st.nextToken());
                
                total+=x;
                if(x == 1){
                    one++;
                }
                else{
                    two++;
                }
            }
            
            if(total%2 == 0){
                half = total/2;
                
                if(half%2 == 1 && one == 0){
                    sb.append("NO\n");
                }
                else{
                    sb.append("YES\n");
                }
            }
            else{
                sb.append("NO\n");
            }
        }
        
        System.out.print(sb.toString());
    }
}