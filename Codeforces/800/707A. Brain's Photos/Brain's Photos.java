import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        st = new StringTokenizer(br.readLine(), " ");
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        String color;
        
        boolean colored = false;
        
        for(int i = 0;i<n;i++){
            st = new StringTokenizer(br.readLine()," ");
            
            for(int j = 0;j<m;j++){
                color = st.nextToken();
                
                if("C".equals(color) || "M".equals(color) || "Y".equals(color)){
                    colored = true;
                    break;
                }
            }
        }
        
        System.out.println(colored?"#Color":"#Black&White");
    }
}