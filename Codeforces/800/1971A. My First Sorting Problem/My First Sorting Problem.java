import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine());

        int x,y;
        
        while(tc-->0){
            st = new StringTokenizer(br.readLine()," ");
            x = Integer.parseInt(st.nextToken());
            y = Integer.parseInt(st.nextToken());

            if(x<y){
                sb.append(x).append(" ").append(y).append("\n");
            }
            else{
                sb.append(y).append(" ").append(x).append("\n");
            }
        }

        System.out.print(sb.toString());
    }
}