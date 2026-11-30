import java.util.*;

class Solution {
    public String solution(String my_string) {
        StringBuilder sb = new StringBuilder();
        
        char[] str = my_string.toLowerCase().toCharArray();
        
        Arrays.sort(str);
        
        for(char c : str){
            sb.append(c);
        }
        
        return sb.toString();
    }
}