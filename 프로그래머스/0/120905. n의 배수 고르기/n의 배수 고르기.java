import java.util.*;

class Solution {
    public int[] solution(int n, int[] numlist) {
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int x : numlist){
            if(x%n == 0){
                list.add(x);
            }
        }
        
        int[] answer = list.stream().mapToInt(Integer::valueOf).toArray();
        
        return answer;
    }
}