class Solution {
    public String solution(String my_string) {
        char[] big = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        char[] small = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        
        char[] input = my_string.toCharArray();
        
        StringBuilder sb = new StringBuilder();
        
        for(char c : input){
            if('a'<=c && c<='z'){
                sb.append(big[c-'a']);        
            }
            else{
                sb.append(small[c-'A']);
            }
        }
        
        return sb.toString();
    }
}