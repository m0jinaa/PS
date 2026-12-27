import java.util.*;

class Solution {
    public int[] solution(int[] arr) {
        LinkedList<Integer> list = new LinkedList<>();
        
        for(int x : arr){
            for(int i = 0;i<x;i++){
                list.add(x);
            }
        }
        
        return list.stream().mapToInt(Integer::valueOf).toArray();
    }
}