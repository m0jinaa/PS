import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine(), " ");

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        long[][] pascal = new long[n+1][n+1];

        pascal[0][0] = 1%k;
        
        for(int i = 0;i<n;i++){
            for(int j = 0;j<=i;j++){
                pascal[i+1][j] = (pascal[i+1][j]+pascal[i][j])%k;
                pascal[i+1][j+1] = (pascal[i+1][j+1]+pascal[i][j])%k;
            }
        }

        int answer = 0;
        
        for(int i = 0;i<=n;i++){
            for(int j = 0;j<=i;j++){
                if(pascal[i][j] == 0){
                    answer++;
                }
            }
        }

        System.out.println(answer);   
    }
}