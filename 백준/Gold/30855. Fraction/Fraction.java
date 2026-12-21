import java.util.*;
import java.io.*;

public class Main {
    
    static class Fraction {
        
        // x/y 형태
        long x,y;
        
        public Fraction(long x, long y){
            this.x = x;
            this.y = y;
        }
        
        public Fraction(long x){
            this.x = x;
            this.y = 1L;
        }
        
        public static Fraction compute(Fraction a, Fraction b, Fraction c){
            // b/c
            Fraction d = new Fraction(b.x*c.y,b.y*c.x);
            
            // 기약분수로
            d.makeItPrime();
            
            //a+(b/c)
            Fraction e = new Fraction(a.y*d.x+d.y*a.x,a.y*d.y);
            
            // 기약분수로
            e.makeItPrime();
            
            return e;
        }
        
        public void makeItPrime(){
            long gcd = getGCD(this.x, this.y);
            
            this.x /= gcd;
            this.y /= gcd;
        }
        
        private long getGCD(long a, long b){
            long t;
            
            while(b != 0){
                t = a % b;
                a = b;
                b = t;
            }
            
            return a;
        }
    }
    
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int n = Integer.parseInt(br.readLine());
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    Stack<Fraction> stack = new Stack<>();
	    
	    int v = 0;
	    
	    String now;
	    
	    final String OPEN = "(";
	    final String CLOSE = ")";
	    
	    Fraction a,b,c,r;
	    
	    boolean wrong = false;
	    long x;
	    
	    while(n-- > 0){
	        now = st.nextToken();
	        
	        if(OPEN.equals(now)){
	            v++;
	        }
	        else if(CLOSE.equals(now)){
	            if(stack.size()<3){
	                wrong = true;
	                break;
	            }
	            
	            c = stack.pop();
	            b = stack.pop();
	            a = stack.pop();
	            
	            r = Fraction.compute(a,b,c);
	            
	            stack.add(r);
	            v--;
	        }
	        else{
	            x = Long.parseLong(now);
	            stack.add(new Fraction(x));
	        }
	    }
	    
	    if(!wrong && v == 0 && stack.size() == 1){
	        r = stack.pop();
	        
	        sb.append(r.x).append(" ").append(r.y).append("\n");
	    }
	    else{
	        sb.append("-1\n");
	    }

	    System.out.print(sb.toString());
	}
}