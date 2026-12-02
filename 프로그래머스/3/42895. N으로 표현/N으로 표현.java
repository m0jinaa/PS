import java.util.*;

class Solution {
    public int solution(int N, int number) {
        
        HashSet<Integer>[] dp = new HashSet[9];
        
        for(int i = 1;i<9;i++){
            dp[i] = new HashSet<>();
        }
        
        dp[1].add(N);
        
        HashSet<Integer> A,B;
        
        int x = N;
        
        for(int i = 2;i<9;i++){
            for(int j = 1;j<i;j++){
                A = dp[j];
                B = dp[i-j];
                
                for(int a : A){
                    for(int b : B){
                        dp[i].add(a+b);
                        dp[i].add(a-b);
                        dp[i].add(a*b);
                        if(b!=0){
                            dp[i].add(a/b);
                        }
                    }
                }
            }
            x = x*10+N;
            dp[i].add(x);
        }
        
        int answer = -1;
        
        for(int i = 1;i<9;i++){
            if(dp[i].contains(number)){
                answer = i;
                break;
            }
        }
        
        return answer;
    }
}