import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine());

        long n,k;
        long x;
        
        while(tc-->0){
            st = new StringTokenizer(br.readLine()," ");

            n = Long.parseLong(st.nextToken());
            k = Long.parseLong(st.nextToken());

            k = k*(long)Math.ceil(n*1.0/k);
                   
            x = (long)Math.ceil(k*1.0/n);

            sb.append(x).append("\n");
        }

        System.out.print(sb.toString());
    }
}