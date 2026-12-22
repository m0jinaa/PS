import java.util.*;

class Solution {
    boolean[] v;
    ArrayList<Integer>[] connectedTo;
    int[][] dp;
    
    int getCnt(int x, int d){
        if(dp[x][d]!=-1){
            return dp[x][d];
        }
                
        int cnt = d;
        
        int c;
        
        for(int nx : connectedTo[x]){
            if(v[nx]){
                continue;
            }    
            v[nx] = true;
            
            c = getCnt(nx,1);
            
            if(d == 1){
                c = Math.min(c,getCnt(nx,0));
            }
            
            cnt+=c;
            
            v[nx] = false;
        }
        
        return dp[x][d] = cnt;
    }
    
    public int solution(int n, int[][] lighthouse) {
        
        connectedTo = new ArrayList[n+1];
        v = new boolean[n+1];
        dp = new int[n+1][2];
        
        for(int i = 1;i<=n;i++){
            connectedTo[i] = new ArrayList<>();
            Arrays.fill(dp[i],-1);
        }
        
        for(int[] edge: lighthouse){
            connectedTo[edge[0]].add(edge[1]);
            connectedTo[edge[1]].add(edge[0]);
        }
        
        v[1] = true;
        
        int answer = Math.min(getCnt(1,0),getCnt(1,1));
        
        return answer;
    }
}