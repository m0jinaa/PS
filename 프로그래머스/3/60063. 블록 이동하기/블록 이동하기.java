import java.util.*;

class Solution {
    int n,m;
    
    class Robot {
        int d,x,y,t;
        public Robot(int d, int x, int y, int t){
            this.d = d;
            this.x = x;
            this.y = y;
            this.t = t;
        }
    }
    
    LinkedList<Robot> q;
    boolean[][][]v;
    int[][] map;
    
    int[][][] dx = new int[][][]{{{0,0},{0,0},{1,1},{-1,-1}},{{-1,0},{-1,0},{0,1},{-2,-1}}};
    int[][][] dy = new int[][][]{{{0,1},{-2,-1},{-1,0},{-1,0}},{{1,1},{-1,-1},{0,0},{0,0}}};
    int[][][] rx = new int[][][]{{{-1,-1,0},{-1,-1,0},{1,1,1},{1,1,1}},{{0,-1,0},{0,-1,-1},{0,-1,0},{0,-1,-1}}};
    int[][][] ry = new int[][][]{{{-1,0,0},{-1,0,-1},{-1,0,0},{-1,0,-1}},{{1,1,1},{1,1,1},{-1,-1,0},{-1,-1,0}}};
    
    boolean inRange(int x, int y){
        return !(x<0 || x>=n || y<0 || y>=m);
    }
    
    int getMinMove(){
        q.add(new Robot(0,0,1,0));
        v[0][0][1] = true;
        
        Robot now;
        int nx = -1,ny = -1;
        
        int ret = -1;
        
        boolean possible;
        
        while(!q.isEmpty()){
            now = q.poll();
            
            if(now.x == n-1 && now.y == m-1){
                ret = now.t;
                break;
            }
            
            // 이동
            for(int i = 0;i<4;i++){
                possible = true;
                for(int j = 0;j<2;j++){
                    nx = now.x+dx[now.d][i][j];
                    ny = now.y+dy[now.d][i][j];
                    
                    if(!inRange(nx,ny) || map[nx][ny] == 1){
                        possible = false;
                        break;
                    }
                }

                if(!possible || v[now.d][nx][ny]){
                    continue;
                }
                
                v[now.d][nx][ny] = true;
                q.add(new Robot(now.d, nx, ny, now.t+1));
            }
            
            // 회전
            for(int i = 0;i<4;i++){
                possible = true;
                for(int j = 0;j<3;j++){
                    nx = now.x+rx[now.d][i][j];
                    ny = now.y+ry[now.d][i][j];
                    
                    if(!inRange(nx,ny) || map[nx][ny] == 1){
                        possible = false;
                        break;
                    }
                }
                
                if(!possible || v[1 - now.d][nx][ny]){
                    continue;
                }
                
                v[1 - now.d][nx][ny] = true;
                q.add(new Robot(1 - now.d, nx, ny, now.t+1));
            }            
        }
        
        return ret;
    }
    public int solution(int[][] board) {
        n = board.length;
        m = board[0].length;
        
        map = board;
        v = new boolean[2][n][m];
        q = new LinkedList<>();

        int answer = getMinMove();
        
        return answer;
    }
}