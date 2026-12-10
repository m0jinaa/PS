import java.util.*;

class Solution {
    final int INF = 1_000_000_007;
    int ALLDONE;
    int[] dx = new int[]{0,0,1,-1};
    int[] dy = new int[]{1,-1,0,0};
    
    int N,M,P;
    char[][] map;
    int[][] location;
    int[] condition;
    int[][] dist;
    int[][] dp;
    boolean[][] v;
    
    LinkedList<Loc> q;
    
    boolean inRange(int x, int y){
        return !(x<0 || x>=N || y<0 || y>=M);
    }
    
    static class Loc{
        int x,y,t;
        public Loc(int x, int y, int t){
            this.x = x;
            this.y = y;
            this.t = t;
        }
    }
    
    int fillDist(int s, int e){
        q.clear();
        
        for(int i = 0;i<N;i++){
            Arrays.fill(v[i],false);
        }
        
        q.add(new Loc(location[s][1],location[s][2],0));
        v[location[s][1]][location[s][2]] = true;
        
        Loc now;
        int nx,ny;
        
        int d = INF;
        
        while(!q.isEmpty()){
            now = q.poll();
            
            if(now.x == location[e][1] && now.y == location[e][2]){
                d = now.t;
                break;
            }
            
            for(int i = 0;i<4;i++){
                nx = now.x+dx[i];
                ny = now.y+dy[i];
                
                if(!inRange(nx,ny) || map[nx][ny] == '#' || v[nx][ny]){
                    continue;
                }
                v[nx][ny] = true;
                q.add(new Loc(nx,ny, now.t+1));
            }
        }
        
        return dist[s][e] = dist[e][s] = d;
        
    }
    
    int getDist(int s, int e){
        
        // 같은 층인 경우
        if(location[s][0] == location[e][0]){
            return dist[s][e];
        }
        else{
            return dist[0][s]+Math.abs(location[s][0]-location[e][0])+dist[0][e];
        }
    }
    
    void fill(){
        dp[1][0] = 0;
        
        int nm;
        
        for(int m = 0;m<ALLDONE;m++){
            for(int p = 1;p<=P;p++){
                
                if(dp[p][m] == INF){
                    continue;
                }
                
                for(int np = 1;np<=P;np++){
                    // 이미 켜진 패널
                    if((m & (1<<(np-1))) != 0){
                        continue;
                    }
                    
                    // 선행 조건 충족 X
                    if((condition[np] & m) != condition[np]){
                        continue;
                    }
                    
                    nm = m | (1<<(np-1));
                    
                    dp[np][nm] = Math.min(dp[np][nm], dp[p][m]+getDist(p,np));
                }
            }
        }
    }
    
    public int solution(int h, String[] grid, int[][] panels, int[][] seqs) {
        N = grid.length;
        M = grid[0].length();
        P = panels.length;
        
        ALLDONE = (1<<P)-1;
        
        q = new LinkedList<>();
        
        map = new char[N][];
        dp = new int[P+1][ALLDONE+1];
        location = new int[P+1][3];
        v = new boolean[N][M];
        dist = new int[P+1][P+1];
        
        for(int i = 0;i<N;i++){
            map[i] = grid[i].toCharArray();
            
            //엘리베이터 위치 확인
            for(int j = 0;j<M;j++){
                if(map[i][j] == '@'){
                    location[0][1] = i;
                    location[0][2] = j;
                }
            }
        }
        
        // 패널 위치 저장        
        for(int i = 0;i<P;i++){
            location[i+1] = new int[]{panels[i][0]-1, panels[i][1]-1, panels[i][2]-1};
        }

        // 엘리베이터에서 각 패널까지의 거리 측정
        for(int i = 1;i<=P;i++){
            fillDist(0,i);
        }        
        
        for(int i = 1;i<=P;i++){
            for(int j = 1;j<=P;j++){
                //같은 층이 아닌 경우
                if(location[i][0] != location[j][0]){
                    continue;
                }
                
                fillDist(i,j);
            }
        }
        
        condition = new int[P+1];
        
        // 선제 조건 정리
        for(int[] seq : seqs){
            condition[seq[1]] |= (1<<(seq[0]-1));
        }
        
        for(int i = 0;i<=P;i++){
            Arrays.fill(dp[i],INF);
        }
        
        fill();
        
        int answer = INF;
        

        for(int i = 1;i<=P;i++){
            answer = Math.min(answer,dp[i][ALLDONE]);
        }
        
        return answer;
    }
}