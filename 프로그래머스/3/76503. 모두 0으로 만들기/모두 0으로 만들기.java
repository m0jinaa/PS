import java.util.*;

class Solution {
    public long solution(int[] a, int[][] edges) {
        long sum = Arrays.stream(a).sum();
                
        if(sum != 0L){
            return -1L;
        }
        
        long answer = 0;
        
        int n = a.length;
        long[] A = new long[n];

        ArrayList<Integer>[]connectedTo = new ArrayList[n];

        for(int i = 0;i<n;i++){
            connectedTo[i] = new ArrayList<>();
            A[i] = a[i]*1L;
        }

        boolean[] v = new boolean[n];
        
        
        for(int[] edge : edges){
            connectedTo[edge[0]].add(edge[1]);
            connectedTo[edge[1]].add(edge[0]);
        }
        int[] parent = new int[n];
        
        Stack<Integer> tree = new Stack<>();
        LinkedList<Integer> q = new LinkedList<>();
        
        tree.add(0);
        q.add(0);
        int x;
        v[0] = true;
        
        while(!q.isEmpty()){
            x = q.poll();
            
            for(int nx : connectedTo[x]){
                if(v[nx]){
                    continue;
                }
                v[nx] = true;
                parent[nx] = x;
                q.add(nx);
                tree.add(nx);
            }
        }
        
        while(!tree.isEmpty()){
            x = tree.pop();
            
            answer += Math.abs(A[x]);
            A[parent[x]]+=A[x];
        }
        
        return answer;
    }
}