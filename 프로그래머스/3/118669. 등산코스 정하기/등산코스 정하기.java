import java.util.*;

class Solution {
    final int INF = 1_000_000_007;
    
    class Node implements Comparable<Node>{
        int x, intensity;
        
        public Node(int x, int intensity){
            this.x = x;
            this.intensity = intensity;
        }
        
        @Override
        public int compareTo(Node h){
            if(this.intensity != h.intensity){
                return this.intensity-h.intensity;
            }
            else{
                return this.x - h.x;
            }
        }
    }
    
    public int[] solution(int n, int[][] paths, int[] gates, int[] summits) {
        
        // 봉우리 표시
        boolean[] peak = new boolean[n+1];
        
        for(int p : summits){
            peak[p] = true;
        }
        
        
        // 등산로 정보 저장
        ArrayList<Node>[] connectedTo = new ArrayList[n+1];
        
        for(int i = 1;i<=n;i++){
            connectedTo[i] = new ArrayList<>();
        }
        
        int a,b,c;
        
        for(int[] path : paths){
            
            a = path[0];
            b = path[1];
            c = path[2];
            
            connectedTo[a].add(new Node(b,c));
            connectedTo[b].add(new Node(a,c));        
        }
        
        
        // intensity 작은 순 -> 현재 위치 번호 작은 순
        PriorityQueue<Node> q = new PriorityQueue<>();
        
        int[] minIntensity = new int[n+1];
        
        Arrays.fill(minIntensity,INF);
        
        for(int g : gates){
            minIntensity[g] = 0;
            q.add(new Node(g,0));
        }
        
        Node now;
        
        int nx, nv;
        
        int minPeak = n+1;
        int minPeakIntensity = INF;
        
        while(!q.isEmpty()){
            now = q.poll();
            
            // 이미 살펴본 지점
            if(minIntensity[now.x] < now.intensity){
                continue;
            }
            
            // 봉우리 도착
            if(peak[now.x]){
                if(now.intensity < minPeakIntensity  || (now.intensity == minPeakIntensity && minPeak>now.x)){
                    minPeak = now.x;
                    minPeakIntensity = now.intensity;
                }
                
                continue;
            }
            
            for(Node next : connectedTo[now.x]){
                nx = next.x;
                nv = Math.max(now.intensity,next.intensity);
                
                if(minIntensity[nx] > nv){
                    minIntensity[nx] = nv;
                    q.add(new Node(nx,nv));
                }
            }
        }
        
        return new int[]{minPeak, minPeakIntensity};
    }
}