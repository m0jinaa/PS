import java.util.*;

class Solution {
    final int MIN_INF = -1_000_000_007;
    final int MAX_INF = 1_000_000_007;
    String[] operation;
    int n;
    int[][] minDp,maxDp;
    
    int getMax(int s, int e){
        if(maxDp[s][e] != MIN_INF){
            return maxDp[s][e];
        }
        else if(s == e){
            return maxDp[s][e] = Integer.parseInt(operation[s]);
        }
        
        int max = MIN_INF;
        
        for(int m = s + 1; m < e; m += 2){
            if("+".equals(operation[m])){
                max = Math.max(max,getMax(s,m-1)+getMax(m+1,e));
            }
            else{
                max = Math.max(max,getMax(s,m-1)-getMin(m+1,e));
            }
        }
        
        return maxDp[s][e] = max;
    }
    
    int getMin(int s, int e){
        if(minDp[s][e] != MAX_INF){
            return minDp[s][e];
        }
        else if(s == e){
            return minDp[s][e] = Integer.parseInt(operation[s]);
        }
        
        int min = MAX_INF;
        
        for(int m = s + 1; m < e; m += 2){
            if("+".equals(operation[m])){
                min = Math.min(min,getMin(s,m-1)+getMin(m+1,e));
            }
            else{
                min = Math.min(min,getMin(s,m-1)-getMax(m+1,e));
            }
        }
        
        return minDp[s][e] = min;
    }
    public int solution(String arr[]) {
        
        n = arr.length;
        minDp = new int[n][n];
        maxDp = new int[n][n];
        operation = arr;
        
        for(int i = 0;i<n;i++){
            Arrays.fill(minDp[i], MAX_INF);
            Arrays.fill(maxDp[i], MIN_INF);
        }
        
        return getMax(0,n-1);
    }
}