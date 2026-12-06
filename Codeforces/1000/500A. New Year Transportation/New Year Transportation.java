import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine()," ");

        int n = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine()," ");

        int[] A = new int[n+1];

        for(int i = 1;i<n;i++){
            A[i] = Integer.parseInt(st.nextToken());
        }

        int now = 1;

        boolean possible = false;
        while(now<=t){
            if(now == t){
                possible = true;
                break;
            }
            now = now+A[now];
        }

        System.out.print(possible?"YES\n":"NO\n");
    }
}