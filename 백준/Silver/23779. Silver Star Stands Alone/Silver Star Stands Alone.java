import java.util.*;
import java.io.*;

public class Main {
    static boolean[] isPrime;
    static ArrayList<Integer> primeList;
    
    static void init(int p){
        isPrime = new boolean[p+1];
        primeList = new ArrayList<>();
        
        Arrays.fill(isPrime,true);

        isPrime[0] = isPrime[1] = false;

        for(int i =2;i<=p;i++){
            if(!isPrime[i]){
                continue;
            }    
            primeList.add(i);

            for(int j = i*i;j<=p;j+=i){
                isPrime[j] = false;
            }
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int p = Integer.parseInt(br.readLine());

        init(p);

        int[] prime = primeList.stream().mapToInt(Integer::valueOf).toArray();

        int n = prime.length;
        
        long[] dp = new long[n];
        
        dp[0] = 1L;

        for(int i = 1;i<n;i++){
            for(int j = i-1;j>=0;j--){
                if(prime[i]-prime[j]>14){
                    break;
                }
                dp[i]+=dp[j];
            }
        }

        System.out.println(dp[n-1]);
        
    }
}