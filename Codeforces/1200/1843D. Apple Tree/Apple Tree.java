import java.util.*;
import java.io.*;

public class Main {
    static ArrayList<Integer>[] connectedTo;
    static int[] child;
    static boolean[] v;
    static int countChild(int x){
        int c = 0;

        boolean noChild = true;
        
        for(int y : connectedTo[x]){
            if(v[y]){
                continue;
            }
            v[y] = true;
            noChild = false;
            c += countChild(y);
        }

        return child[x] = noChild?1:c;
    }
    
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine());
        
        int n, q;
        int a, b;
        long answer;
        
        while(tc-->0){
            n = Integer.parseInt(br.readLine());

            v = new boolean[n+1];
            child = new int[n+1];
            connectedTo = new ArrayList[n+1];

            for(int i = 1;i<=n;i++){
                connectedTo[i] = new ArrayList<>();
            }

            for(int i = 1;i<n;i++){
                st = new StringTokenizer(br.readLine()," ");

                a = Integer.parseInt(st.nextToken());
                b = Integer.parseInt(st.nextToken());

                connectedTo[a].add(b);
                connectedTo[b].add(a);
            }

            v[1] = true;
            countChild(1);

            q = Integer.parseInt(br.readLine());

            while(q-->0){
                st = new StringTokenizer(br.readLine()," ");
                
                a = Integer.parseInt(st.nextToken());
                b = Integer.parseInt(st.nextToken());

                answer = 1L*child[a]*child[b];
                
                sb.append(answer).append("\n");
            }
        }

        System.out.print(sb.toString());
    }
}