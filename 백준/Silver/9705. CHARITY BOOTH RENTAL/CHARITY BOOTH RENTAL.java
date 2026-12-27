import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int t = 0;
        
        long n;
        long answer;
        
        while (true) {
            n = Long.parseLong(br.readLine());
            
            if (n == 0) {
                break;
            }
            
            t++;
            
            answer = (n < 6) ? 0 : ((n - 3) * (n - 3) + 6)/12;
            
            sb.append("Case #").append(t).append(": ").append(n).append(":").append(answer).append("\n");
        }
        
        System.out.print(sb.toString());
    }
}