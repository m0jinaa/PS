import java.util.*;

class Solution {
    class Dot{
        int x,y;
        public Dot(int x, int y){
            this.x = x;
            this.y = y;
        }
    }
    
    public String[] solution(int[][] line) {
        
        int n = line.length;
        
        int a,b,c,d,e,f;
        long p,q,r;
        
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        
        LinkedList<Dot> list = new LinkedList<>();
        
        int x,y;
        
        for(int i = 0;i<n;i++){
            for(int j = i+1;j<n;j++){
                a = line[i][0];        
                b = line[i][1];        
                c = line[j][0];        
                d = line[j][1];        
                e = line[i][2];        
                f = line[j][2];
                
                //평행
                if(1L*a*d-1L*b*c == 0){
                    continue;
                }
                
                p = 1L*a*d-1L*b*c;
                q = 1L*b*f-1L*e*d;
                r = 1L*e*c-1L*a*f;
                
                //정수 아니면 패스
                if(q%p !=0 || r%p!=0){
                    continue;
                }
                
                x = (int)(q/p);
                y = (int)(r/p);
                
                minX = Math.min(minX,x);
                minY = Math.min(minY,y);
                maxX = Math.max(maxX,x);
                maxY = Math.max(maxY,y);
                
                list.add(new Dot(x,y));
            }
        }

        int R = maxX-minX+1;
        int C = maxY-minY+1;

        char[][] map = new char[C][R];

        for(int i = 0;i<C;i++){
            Arrays.fill(map[i],'.');
        }

        for(Dot dot : list){
            x = dot.x-minX;
            y = dot.y-minY;
            map[C-1-y][x] = '*';
        }

        String[] answer = new String[C];

        for(int i = 0;i<C;i++){
            answer[i] = String.valueOf(map[i]);
        }

        return answer;

    }
}