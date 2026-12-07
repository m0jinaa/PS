import java.util.*;
import java.io.*;

public class Main {
    static int N,M;
    
    static int[] dx = new int[]{0,0,1,-1};
    static int[] dy = new int[]{1,-1,0,0};
    static char[][] map;
    static boolean[][] v;
    static LinkedList<Loc> q;
    
    static class Loc{
        int x,y;
        public Loc(int x, int y){
            this.x = x;
            this.y = y;
        }
    }
    
    static boolean inRange(int x, int y){
        return !(x<0 || x>=N || y<0 || y>=M);    
    }

    static int getReachableCount(int x, int y){
        
        q.add(new Loc(x,y));
        v[x][y] = true;

        Loc now;
        int nx,ny,mx,my;

        int cnt = 0;
        
        while(!q.isEmpty()){
            now = q.poll();

            for(int i = 0;i<4;i++){
                nx = now.x+dx[i];
                ny = now.y+dy[i];

                if(!inRange(nx,ny) || map[nx][ny] !=' ' || v[nx][ny]){
                    continue;
                }

                v[nx][ny] = true;
                q.add(new Loc(nx,ny));

                if(nx%2!=0 && ny%2!=0){
                    cnt++;
                }
            }
        }

        return cnt;
    }
    
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine()," ");

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        N = 2*n+1;
        M = 2*m+1;
        
        map = new char[N][M];
        v = new boolean[N][M];
        
        char[] row;

        int l;
        
        for(int i = 0;i<N;i++){
            row = br.readLine().toCharArray();

            l = row.length;
            for(int j = 0;j<l;j++){
                map[i][j] = row[j];
            }

            for(int j = l;j<M;j++){
                map[i][j] = ' ';
            }
        }

        int answer = n*m;

        q = new LinkedList<>();
        
        for(int i = 1;i<N;i+=2){
            if(map[i][0] == ' ' && !v[i][0]){
                answer -= getReachableCount(i,0);
            }
            
            if(map[i][M-1] == ' ' && !v[i][M-1]){
                answer -= getReachableCount(i,M-1);
            }
        }
        
        for(int i = 1;i<M;i+=2){
            if(map[0][i] == ' ' && !v[0][i]){
                answer -= getReachableCount(0,i);
            }
            
            if(map[N-1][i] == ' ' && !v[N-1][i]){
                answer -= getReachableCount(N-1,i);
            }
        }

        System.out.println(answer);
    }
}