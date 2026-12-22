import java.util.*;
import java.io.*;

public class Main {
    static int[] tree;
    static Map<Integer,Integer> numToInd;
    
    // 저장하면서 현재 저장하는 값보다 큰 것의 개수 리턴
    static int update(int s, int e, int x, int ind){
        if(s == e){
            return tree[ind]++;
        }
        else{
            tree[ind]++;
            int mid = (s+e)/2;
            
            if(x<=mid){
                return update(s,mid,x,2*ind)+tree[2*ind+1];
            }
            else{
                return update(mid+1,e,x,2*ind+1);
            }
        }
    }
    
    //뒤에서부터 세었을 때 c번째인꺼 리턴
    static int get(int s, int e, long c, int ind){
        
        if(s==e){
            return s;
        }
        else{
            int mid = (s+e)/2;
            if(tree[2*ind+1]<c){
                return get(s,mid,c-tree[2*ind+1],2*ind);
            }
            else{
                return get(mid+1,e,c,2*ind+1);
            }
        }
    }
    
	public static void main(String[] args) throws Exception {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringTokenizer st;
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    int n = Integer.parseInt(st.nextToken());
	    long k = Long.parseLong(st.nextToken());
	    
	    int[] A = new int[n];
	    int[] indToNum = new int[n];
	    numToInd = new HashMap<>();
	    
	    st = new StringTokenizer(br.readLine()," ");
	    
	    for(int i = 0;i<n;i++){
	        A[i] = Integer.parseInt(st.nextToken());
	        indToNum[i] = A[i];
	    }

	    // 원소 범위가 세그먼트트리하기에는 너무 커서 값 압축
	    Arrays.sort(indToNum);
	    
	    for(int i = 0;i<n;i++){
	        numToInd.put(indToNum[i],i);
	    }
	    
	    //세그먼트 트리 크기
	    int MAX = (int)Math.pow(2,(int)Math.ceil(Math.log10(n)/Math.log10(2))+1);
	    
	    tree = new int[MAX];
	    
	    int c;
	    
	    int answer = -1;
	    
	    int ind;
	    
	    for(int i = 0;i<n;i++){
	        ind = numToInd.get(A[i]);
	        c = update(0,n-1,ind,1);
	        
	        if(c == 0){
	            continue;
	        }
	        else if(c+1<k){
	            k-=(c+1);
	        }
	        else{
	            answer = indToNum[get(0,n-1,k,1)];
	            break;
	        }
	    }
	    
	    System.out.println(answer);
	}
}