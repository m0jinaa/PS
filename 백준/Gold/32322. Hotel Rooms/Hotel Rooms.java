import java.util.*;
import java.io.*;

public class Main {
	static int n;
	static int[] tree;
	
	static void reserve(int s, int e, int x, int t){
        tree[t]++;
	    if(s == e){
	        return;
	    }
	    else{
	        int mid = (s+e)/2;
	        
	        if(x<=mid){
	            reserve(s,mid,x,2*t);
	        }
	        else{
	            reserve(mid+1,e,x,2*t+1);
	        }
	    }
	}
	
	static int getReserved(int s, int e, int l, int r, int t){
	    if(l<=s && e<=r){
	        return tree[t];
	    }
	    else if(e<l || r<s){
	        return 0;
	    }
	    else{
	        int mid = (s+e)/2;
	        
	        return getReserved(s,mid,l,r,2*t)+getReserved(mid+1,e,l,r,2*t+1);
	    }
	}
	
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    n = Integer.parseInt(st.nextToken());
	    int q = Integer.parseInt(st.nextToken());
	    
	    int N = (int)Math.pow(2,Math.ceil(Math.log10(n)/Math.log10(2))+1);
	    
	    tree = new int[N];
	    
	    String com;
	    int s,e;
	    int x;
	    
	    while(q-->0){
	        st = new StringTokenizer(br.readLine()," ");
	        
	        com = st.nextToken();
	        
	        switch(com){
	            case "A":
	                s = Integer.parseInt(st.nextToken());
	                e = Integer.parseInt(st.nextToken());
	                
	                sb.append(e-s+1-getReserved(1,n,s,e,1)).append("\n");
	                break;
                case "R":
                    x = Integer.parseInt(st.nextToken());
                    
                    reserve(1,n,x,1);
                    break;
	        }
	    }
	    
	    System.out.println(sb.toString());
	}
}