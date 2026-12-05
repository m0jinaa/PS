import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int answer = 0;
        
        if(n%2 == 0){
            answer = (int)Math.pow(2,n/2);
        }

        System.out.println(answer);
    }
}