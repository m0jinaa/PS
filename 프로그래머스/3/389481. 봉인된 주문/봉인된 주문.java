import java.util.*;

class Solution {
    char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
    
    long stringToInd(String s){
        char[] row = s.toCharArray();
        long ind = 0L;
        
        for(char c : row){
            ind*=26;
            ind+=(c-'a')+1;
        }
        
        return ind;
    }
    
    String indToString(long ind){
        String ret = "";
        int p;
        
        while(ind>0){
            ind--;
            p = (int)(ind%26);
            ret = alphabet[p]+ret;
            ind /= 26;
        }
        
        return ret;
    }
    public String solution(long n, String[] bans) {
        
        Arrays.sort(bans,(a,b)->{
            if(a.length()==b.length()){
                return a.compareTo(b);
            }
            else{
                return a.length()-b.length();
            }
        });
                
        char[] row;
        
        for(String ban : bans){
            if(stringToInd(ban) <= n){
                n++;
            }            
        }
        
        String answer = indToString(n);
        return answer;
    }
}