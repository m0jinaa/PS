import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
        
        st = new StringTokenizer(br.readLine()," ");
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
        
        char[][] map = new char[n][];
        
        for(int i = 0;i<n;i++){
            map[i] = br.readLine().toCharArray();
        }
        
        int o,x,y;
        
        boolean rev = false;
        
        int sx = 0;
        int sy = 0;
        
        int r,c;
        
        while(q-->0){
            st = new StringTokenizer(br.readLine()," ");
            
            o = Integer.parseInt(st.nextToken());
            
            if(o == 1){
                x = Integer.parseInt(st.nextToken())-1;
                y = Integer.parseInt(st.nextToken())-1;
                
                if(rev){
                    sx = (sx-x+n)%n;
                    sy = (sy-y+m)%m;
                }
                else{
                    sx = (sx+x+n)%n;
                    sy = (sy+y+m)%m;
                }
                
                rev  = !rev;
            }
            else{
                for (int i = 0; i < n; i++) {
                    r = rev ? (sx - i + n) % n : (sx + i) % n;
                    
                    for (int j = 0; j < m; j++) {
                        c = rev ? (sy - j + m) % m : (sy + j) % m;
                        
                        sb.append(map[r][c]);
                    }
                    
                    sb.append("\n");
                }
            }
        }
        
		System.out.print(sb.toString());
	}
}