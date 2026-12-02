import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine());

        int max = 24*60;

        int h,m;
        int answer;
        
        while(tc-->0){
            st = new StringTokenizer(br.readLine()," ");
            
            h = Integer.parseInt(st.nextToken());        
            m = Integer.parseInt(st.nextToken());        

            answer = max-(h*60+m);

            sb.append(answer).append("\n");
        }

        System.out.print(sb.toString());
    }
}