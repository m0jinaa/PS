class Solution {
    public int solution(int[] cookie) {
        int answer = 0;
        
        int n = cookie.length;
        
        int first = 0;
        int second = 0;
        
        int f,s;
        for(int mid = 1;mid<n;mid++){
            f = mid-1;
            s = mid;
            first = cookie[f];
            second = cookie[s];
            
            while(0<=f && s<n){
                if(first<second){
                    f--;
                    if(f>=0){
                        first+=cookie[f];
                    }
                }
                else if(first>second){
                    s++;
                    if(s<n){
                        second+=cookie[s];
                    }
                }
                else{
                    answer = Math.max(answer,first);
                    f--;
                    s++;
                    
                    if(f>=0){
                        first+=cookie[f];
                    }
                    
                    if(s<n){
                        second+=cookie[s];
                    }
                }
            }
        }
        
        return answer;
    }
}