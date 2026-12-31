import java.util.*;

class Solution {
    public String solution(String code) {
        StringBuilder sb = new StringBuilder();
        
        char[] codes = code.toCharArray();
        
        int n = codes.length;
        
        int mode = 0;
        
        for(int i = 0;i<n;i++){
            if(mode == 0){
                if(codes[i] != '1'){
                    if(i%2 == 0){
                        sb.append(codes[i]);
                    }
                }
                else{
                    mode = 1;
                }
            }
            else{
                if(codes[i] != '1'){
                    if(i % 2 != 0){
                        sb.append(codes[i]);
                    }
                }
                else{
                    mode = 0;
                }
            }
        }
        
        return sb.isEmpty()?"EMPTY":sb.toString();
    }
}