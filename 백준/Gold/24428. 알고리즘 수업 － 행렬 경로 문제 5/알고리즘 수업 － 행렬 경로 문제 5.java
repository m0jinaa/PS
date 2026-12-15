import java.util.*;
import java.io.*;

public class Main {
    static int n;
    
    static int [] dx = new int[]{0,1};
    static int[] dy = new int[]{1,0};
    
    static boolean inRange(int x, int y){
        return !(x<0 || x>=n || y<0 || y>=n);
    }
    
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
        
        n = Integer.parseInt(br.readLine());
        
        long[][] map = new long[n][n];
        int[][] P = new int[n][n];
        long[][][] dp = new long[4][n][n];
        
        // 행렬
        for(int i = 0;i<n;i++){
            st = new StringTokenizer(br.readLine()," ");
            
            for(int j = 0;j<n;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 중간 원소
        int p = Integer.parseInt(br.readLine());
        
        int x,y;
        
        while(p-- > 0){
            st = new StringTokenizer(br.readLine()," ");
        
            x = Integer.parseInt(st.nextToken())-1;
            y = Integer.parseInt(st.nextToken())-1;
        
            P[x][y] = 1;
        }
        
        // 시작 지점
        dp[0][0][0] = map[0][0];
        dp[3][n-1][n-1] = -1;
        
        int np,nx,ny,nc;
        
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n;j++){
                for(int k = 0;k<4;k++){
                    if(dp[k][i][j] == 0){
                        continue;
                    }
                    
                    for(int d = 0;d<2;d++){
                        nx = i+dx[d];
                        ny = j+dy[d];
                        
                        if(!inRange(nx,ny)){
                            continue;
                        }
                        
                        // 중간 원소 중 몇 개 거쳐갔는지
                        np = Math.min(3,k+P[nx][ny]);
                        
                        dp[np][nx][ny] = Math.max(dp[np][nx][ny],dp[k][i][j]+map[nx][ny]);
                    }
                }
            }
        }
        
        System.out.println(dp[3][n-1][n-1]);      
	}
}