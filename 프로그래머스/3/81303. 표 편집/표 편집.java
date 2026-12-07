import java.util.*;

class Solution {
    LinkedList<Row> list;
    Stack<Row> deleted;
    
    class Row {
        Row bef,next;
        int ind;
        
        public Row(Row bef,int ind){
            if(bef != null){
                bef.setNext(this);
            }
            
            this.bef = bef;
            this.next = null;
            this.ind = ind;
        }
        
        public void setNext(Row next){
            this.next = next;
        }
        
        public void setBef(Row bef){
            this.bef = bef;
        }
    }
    
    public String solution(int n, int k, String[] cmd) {
        char[] answer = new char[n];
        
        Arrays.fill(answer,'X');
        
        list = new LinkedList<>();
        deleted = new Stack<>();
        
        Row bef = null;
        Row now;
        
        for(int i = 0;i<n;i++){
            now = new Row(bef,i);
            list.add(now);
            bef = now;
        }
        
        now = list.get(k);
        
        char o;
        int x;
        
        Row row;
        String[] c;
        
        for(String command : cmd){
            c = command.split(" ");
            
            o = c[0].charAt(0);
            
            if(o == 'D'){
                x = Integer.parseInt(c[1]);
                
                while(now.next !=null && x-->0){
                    now = now.next;
                }
            }
            else if(o == 'U'){
                x = Integer.parseInt(c[1]);
                
                while(now.bef !=null && x-->0){
                    now = now.bef;
                }
            }
            else if(o == 'C'){
                if(now.bef != null){
                    now.bef.setNext(now.next);
                }
                
                if(now.next != null){
                    now.next.setBef(now.bef);
                }
                
                deleted.add(now);

                if(now.next == null){
                    now = now.bef;
                }
                else{
                    now = now.next;
                }
            }
            else if(o == 'Z'){
                row = deleted.pop();
                
                if(row.bef != null){
                    row.bef.setNext(row);
                }

                if(row.next != null){
                    row.next.setBef(row);
                }
            }
        }
        
        while(now.bef != null){
            now = now.bef;
        }        
        
        while(now != null){
            answer[now.ind] = 'O';
            now = now.next;
        }
        
        return String.valueOf(answer);
    }
}