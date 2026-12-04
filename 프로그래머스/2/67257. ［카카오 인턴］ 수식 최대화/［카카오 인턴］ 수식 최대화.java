import java.util.*;

class Solution {
    int n;
    long[] input;
    long[] numbers;
    int[] parent;
    boolean[] used;
    int[] order;
    ArrayList<Operation>[] list;
    
    class Operation{
        int a, b;
        
        public Operation(int a, int b){
            this.a = a;
            this.b = b;
        }
    }
    
    void init(){
        parent = new int[n];
        
        for(int i = 0;i<n;i++){
            parent[i] = i;
        }
        
        numbers = input.clone();
    }
    
    int find(int x){
        if(parent[x]!=x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    
    void union(int a, int b, int o){
        a = find(a);
        b = find(b);
        
        long v = (o==1)?(numbers[a]+numbers[b]):(o==2)?(numbers[a]-numbers[b]):(numbers[a]*numbers[b]);
        
        if(a<b){
            numbers[a] = v;
            numbers[b] = 0;
            parent[b] = a;
        }
        else{
            numbers[b] = v;
            numbers[a] = 0;
            parent[a] = b;
        }
    }
        
    long check(){
        init();
        
        //연산자 우선순위에 따라서 계산
        for(int o : order){
            for(Operation p : list[o]){
                union(p.a,p.b,o);
            }
        }
        
        return numbers[0];
    }
    long permutation(int ind){
        if(ind == 3){
            return Math.abs(check());
        }
        
        long max = 0;
        
        for(int i = 1;i<=3;i++){
            if(used[i]){
                continue;
            }
            used[i] = true;
            order[ind] = i;
            max = Math.max(max,permutation(ind+1));
            order[ind] = 0;
            used[i] = false;
        }
        
        return max;
    }
    
    public long solution(String expression) {
        //숫자만 분리
        String[] nums = expression.replaceAll("[\\*\\-\\+]+"," ").trim().split(" ");
        
        //연산자만 분리
        String[] ops = expression.replaceAll("[0-9]+"," ").trim().split(" ");
        
        n = nums.length;
        list = new ArrayList[4];
        
        //숫자 저장
        input = Arrays.stream(nums).mapToLong(Long::parseLong).toArray();
        
        for(int i = 1;i<4;i++){
            list[i] = new ArrayList<>();
        }
        
        int m = ops.length;
        
        //연산자와 숫자 관계 저장
        for(int i = 0;i<m;i++){
            if("+".equals(ops[i])){
                list[1].add(new Operation(i,i+1));
            }    
            else if("-".equals(ops[i])){
                list[2].add(new Operation(i,i+1));
            }    
            else{
                list[3].add(new Operation(i,i+1));
            }    
        }
        
        used = new boolean[4];
        order = new int[3];
        
        return permutation(0);
    }
}