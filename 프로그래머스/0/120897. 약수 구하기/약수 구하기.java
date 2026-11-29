import java.util.*;

class Solution {
    public int[] solution(int n) {
        ArrayList<Integer> q = new ArrayList<>();
        
        for(int i = 1;i<=n;i++){
            if(n%i == 0){
                q.add(i);
            }
        }
        
        int[] answer = q.stream().mapToInt(Integer::valueOf).toArray();
        
        return answer;
    }
}