import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        int n = Integer.parseInt(br.readLine().trim());
        
        st = new StringTokenizer(br.readLine());
        
        int max = 1;
        int l = 1;
        int prev = Integer.parseInt(st.nextToken());
        
        int now;
        
        for (int i = 1; i < n; i++) {
            now = Integer.parseInt(st.nextToken());
        
            if (now > prev) {
                l++;
                if (l > max) {
                    max = l;
                }
            } else {
                l = 1;
            }
            prev = now;
        }
        
        System.out.println(max);
    }
}
