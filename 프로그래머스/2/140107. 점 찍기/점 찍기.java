class Solution {
    public long solution(int k, int d) {
        long answer = 0;
        
        long max;
        
        for(int i = 0;i<=d;i+=k){
            max = (long)Math.sqrt(1L*d*d-1L*i*i);
            answer+=(max/k)+1;
        }
        
        return answer;
    }
}