import java.util.*;
import java.io.*;

public class Main {
    static class Data{
        int ind;
        double t;

        public Data(int ind, double t){
            this.ind = ind;
            this.t = t;
        }
    }
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());
        
        st = new StringTokenizer(br.readLine()," ");

        double[] temperature = new double[n];

        PriorityQueue<Data> minpq = new PriorityQueue<>((a,b)->(a.t == b.t)?a.ind-b.ind:(a.t<b.t)?-1:1);
        
        for(int i = 0;i<n;i++){
            temperature[i] = Double.parseDouble(st.nextToken());
        }
        
        double answer = 0;
        double d;
        double max,min;
        Data data;
        
        for(int i = 0;i<n;i++){
            data = new Data(i,temperature[i]);
            minpq.add(data);

            if(i>=m-1){
                while(minpq.peek().ind<=i-m){
                    minpq.poll();
                }

                max = temperature[i];
                min = minpq.peek().t;

                d = max-min;
                answer = Math.max(answer,d);
            }
        }
        
        
        System.out.print(answer);
    }
}