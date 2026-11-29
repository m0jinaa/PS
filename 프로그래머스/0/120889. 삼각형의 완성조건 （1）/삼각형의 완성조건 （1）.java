class Solution {
    public int solution(int[] sides) {
        
        int a = sides[0];
        int b = sides[1];
        int c = sides[2];
        
        int t;
        
        if(a>b){
            t = a;
            a = b;
            b = t;
        }
        
        if(a>c){
            t = a;
            a = c;
            c = t;
        }
        
        if(b>c){
            t = b;
            b = c;
            c = t;
        }
        
        return (a+b>c)?1:2;
    }
}