import java.util.*;

class Solution {
    public int solution(String my_string) {
        String str = my_string.replaceAll("[^0-9]+"," ").trim();
        
        int answer = 0;

        if(str != null && !"".equals(str)){
            String[] numbers = str.split(" ");
            
            for(String number : numbers){
                answer+=Integer.parseInt(number);
            }
        }
        
        return answer;
    }
}