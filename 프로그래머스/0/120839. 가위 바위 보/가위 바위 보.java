class Solution {
    public String solution(String rsp) {
        StringBuilder sb = new StringBuilder();
        
        char[] hand = rsp.toCharArray();
        
        for(char h : hand){
            if(h-'0' == 0){
                sb.append(5);
            }
            else if(h-'0' == 2){
                sb.append(0);
            }
            else{
                sb.append(2);
            }
        }
        
        return sb.toString();
    }
}