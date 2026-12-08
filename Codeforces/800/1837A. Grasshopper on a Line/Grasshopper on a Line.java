import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        int tc = Integer.parseInt(br.readLine());

        int n,k;
        
        while(tc-->0){
            st = new StringTokenizer(br.readLine()," ");

            n = Integer.parseInt(st.nextToken());    
            k = Integer.parseInt(st.nextToken());    

            if(n%k == 0){
                sb.append("2\n").append(n-1).append(" 1\n");
            }
            else{
                sb.append("1\n").append(n).append("\n");
            }
        }

        System.out.print(sb.toString());
    }
}