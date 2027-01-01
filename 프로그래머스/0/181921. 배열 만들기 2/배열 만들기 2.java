import java.util.*;

class Solution {
    public int[] solution(int l, int r) {
        LinkedList<Integer> list = new LinkedList<>();
        LinkedList<Integer> answer = new LinkedList<>();
        
        list.add(5);
        
        int x;
        
        while(!list.isEmpty()){
            x = list.poll();
            
            if(l<=x && x<=r){
                answer.add(x);
            }
            
            if(x*10<=r){
                list.add(x*10);
            }
            
            if(x*10+5<=r){
                list.add(x*10+5);
            }
        }
        
        if(answer.isEmpty()){
            answer.add(-1);
        }
        return answer.stream().mapToInt(Integer::valueOf).toArray();
    }
}