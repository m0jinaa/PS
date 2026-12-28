import java.util.*;

class Solution {
    HashMap<Long,Long> roomNumber;
    
    long find(long x){
        if(roomNumber.containsKey(x)){
            long ret = find(roomNumber.get(x));
            
            roomNumber.put(x, ret + 1);
            
            return ret;
        }
        else{
            roomNumber.put(x, x + 1);
            
            return x;
        }
    }
    
    public long[] solution(long k, long[] room_number) {
        roomNumber = new HashMap<>();
        
        int n = room_number.length;
        
        long[] answer = new long[n];
        
        for(int i = 0;i < n; i++){
            answer[i] = find(room_number[i]);
        }
        
        return answer;
    }
}