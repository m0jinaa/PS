import java.util.*;
import java.io.*;

public class Main {
    static class Node implements Comparable<Node> {
        int x,c;
        
        public Node(int x, int c){
            this.x = x;
            this.c = c;
        }
        
        @Override
        public int compareTo(Node node){
            if(this.x == node.x){
                return this.c-node.c;
            }
            else{
                return node.x-this.x;
            }
        }
    }
    
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    LinkedList<Node> q = new LinkedList<>();
	    int n,k,x;
	    
	    int answer;
	    
	    Node node;
	    
	    while(tc-->0){
	        st = new StringTokenizer(br.readLine()," ");
	        
	        n = Integer.parseInt(st.nextToken());
	        k = Integer.parseInt(st.nextToken());
	        
	        q.clear();
	        
	        //Array A
	        st = new StringTokenizer(br.readLine()," ");
	        
	        for(int i = 0;i<n;i++){
	            x = Integer.parseInt(st.nextToken());
	            
	            q.add(new Node(x,0));
	        }


            //Array B
	        st = new StringTokenizer(br.readLine()," ");
	        
	        for(int i = 0;i<n;i++){
	            x = Integer.parseInt(st.nextToken());
	            
	            q.add(new Node(x,1));
	        }
	        
	        Collections.sort(q);
	        
	        answer = 0;
	        
	        while(n>0){
	            node = q.poll();
	            
	            if(k == 0 && node.c == 1){
	                continue;
	            }
	            
	            n--;
	            k-=node.c;
	            
	            answer+=node.x;
	        }
	        
	        sb.append(answer).append("\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}