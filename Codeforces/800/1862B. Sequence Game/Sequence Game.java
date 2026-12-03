import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine());
        LinkedList<Integer> sequence = new LinkedList<>();
        
        int n;
        int[] A;
        int m;
        
        while(tc-->0){
            n = Integer.parseInt(br.readLine());

            st = new StringTokenizer(br.readLine()," ");

            A = new int[n];

            for(int i = 0;i<n;i++){
                A[i] = Integer.parseInt(st.nextToken());
            }
            m = n;
                        
            for(int i = 0;i<n;i++){
                if(i!=0 && A[i-1]>A[i]){
                    sequence.add(A[i]);
                    m++;
                }
                sequence.add(A[i]);
            }

            sb.append(m).append("\n");

            while(!sequence.isEmpty()){
                sb.append(sequence.poll()).append(sequence.isEmpty()?"\n":" ");
            }
        }

        System.out.print(sb.toString());
    }
}