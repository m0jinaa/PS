import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine());

        int n;
        int sum;
        
        while(tc-->0){

            n = Integer.parseInt(br.readLine());
            
            sum = 0;

            st = new StringTokenizer(br.readLine()," ");

            for(int i = 1;i<n;i++){
                sum+=Integer.parseInt(st.nextToken());
            }

            sb.append(-sum).append("\n");
        }

        System.out.print(sb.toString());
    }
}