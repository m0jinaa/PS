import java.util.*;

class Solution {
    final int MAX = 2500;
    final String EMPTY = "EMPTY";
    String[] value;
    int[] parent;
    
    int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }    
        
        return parent[x];
    }
    
    void merge(int a, int b){
        a = find(a);
        b = find(b);
               
        if(a==b){
            return;
        }
        
        if(EMPTY.equals(value[a]) && !EMPTY.equals(value[b])){
            parent[a] = b;
            value[a] = EMPTY;
        }
        else{
            parent[b] = a;
            value[b] = EMPTY;
        }
    }
    
    void unMerge(int a){
        int p = find(a);
        String val = value[p];
        
        int[] plist = new int[MAX];
        
        for(int i = 0;i<MAX;i++){
            plist[i] = find(i);
        }
        
        for(int i = 0;i<MAX;i++){
            if(plist[i] == p){
                parent[i] = i;
                value[i] = EMPTY;
            }
        }
        
        value[a] = val;
    }
    
    void update(int a, String val){
        
        int p = find(a);
        
        value[p] = val;
    }
    
    void updateValue(String x, String y){
        int p;
        
        for(int i = 0;i<MAX;i++){
            p = find(i);
            if(p == i && x.equals(value[p])){
                value[p] = y;
            }
        }
    }
    
    String print(int ind){
        int p = find(ind);
        
        return value[p];
    }
    
    public String[] solution(String[] commands) {
        ArrayList<String> answer = new ArrayList<>();
        
        value = new String[MAX];
        parent = new int[MAX];
        
        for(int i = 0;i<MAX;i++){
            parent[i] = i;
            value[i] = EMPTY;
        }
        
        String[] comm;
        
        int a,b,c,d;
        String val,from,to;
        
        int ind,x,y;
        
        for(String command : commands){
            comm = command.split(" ");
            switch(comm[0]){
                case "UPDATE":
                    if(comm.length == 4){
                        a = Integer.parseInt(comm[1])-1;
                        b = Integer.parseInt(comm[2])-1;
                        
                        ind = a*50+b;
                        
                        val = comm[3];
                        
                        update(ind,val);
                    }    
                    else{
                        from = comm[1];
                        to = comm[2];
                        
                        updateValue(from,to);
                    }
                    break;
                    
                case "MERGE":
                    a = Integer.parseInt(comm[1])-1;
                    b = Integer.parseInt(comm[2])-1;
                    c = Integer.parseInt(comm[3])-1;
                    d = Integer.parseInt(comm[4])-1;
                    
                    x = a*50+b;
                    y = c*50+d;
                    
                    merge(x,y);
                    break;
                    
                case "UNMERGE":
                    a = Integer.parseInt(comm[1])-1;
                    b = Integer.parseInt(comm[2])-1;
                    
                    ind = a*50+b;
                    
                    unMerge(ind);
                    break;
                    
                case "PRINT":
                    a = Integer.parseInt(comm[1])-1;
                    b = Integer.parseInt(comm[2])-1;
                    
                    ind = a*50+b;
                    
                    answer.add(print(ind));
                    break;  
            }  
        }
        
        return answer.stream().toArray(String[]::new);
    }
}