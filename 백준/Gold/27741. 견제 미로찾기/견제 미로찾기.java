import java.util.*;
import java.io.*;

public class Main {
    static int n;
    static int[][][] dp;
    static int[][] map;
    static int[] dx = new int[]{0,1};
    static int[] dy = new int[]{1,0};
    
    static boolean inRange(int x, int y){
        return !(x<0 || x>=n || y<0 || y>=n);
    }
    
    public static int getWhoWins(int x, int y, int k){
        if(dp[x][y][k]!=-1){
            return dp[x][y][k];
        }    

        int wins = 0;
        int nx,ny;

        // 1번 행동
        for(int i = 0;i<2;i++){
            for(int j = 1;j<=k;j++){
                nx = x+dx[i]*j;
                ny = y+dy[i]*j;

                // 격자 벗어나거나 벽 있는 칸 도착 시 더 진행 불가
                if(!inRange(nx,ny) || map[nx][ny] == 1){
                    break;
                }

                wins |= (1-getWhoWins(nx,ny,k));
            }
        }

        // 2번 행동
        for(int i = 1;i<k;i++){
            if(k%i != 0){
                continue;
            }
            wins |= (1-getWhoWins(x,y,i));
        }

        return dp[x][y][k] = wins;
    }
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine()," ");
        
        n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        map = new int[n][n];
        dp = new int[n][n][k+1];
        
        for(int i = 0;i<n;i++){
            st = new StringTokenizer(br.readLine()," ");
            
            for(int j = 0;j<n;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                Arrays.fill(dp[i][j],-1);
            }
        }

        int answer = getWhoWins(0,0,k);

        System.out.println(answer);        
    }
}