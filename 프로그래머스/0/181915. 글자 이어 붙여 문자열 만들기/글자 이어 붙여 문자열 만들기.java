import java.util.*;

class Solution {
    public String solution(String my_string, int[] index_list) {
        StringBuilder sb = new StringBuilder();
        
        char[] characters = my_string.toCharArray();
        
        for(int ind : index_list){
            sb.append(characters[ind]);
        }
        
        return sb.toString();
    }
}