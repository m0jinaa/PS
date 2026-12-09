import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine()," ");

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int a = Integer.parseInt(st.nextToken());

        int r = (int)Math.ceil(n*1.0/a);
        int c = (int)Math.ceil(m*1.0/a);

        long answer = 1L*r*c;

        System.out.println(answer);
    }
}