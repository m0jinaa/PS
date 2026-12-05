class Solution {
    public int solution(int[] a) {
        
        int n = a.length;
        
        int[] left = new int[n];
        int[] right = new int[n];
        
        left[0] = a[0];
        
        for(int i = 1; i < n; i++){
            left[i] = Math.min(left[i-1],a[i]);    
        }
        
        right[n-1] = a[n-1];
        
        for(int i = n-2; i >= 0; i--){
            right[i] = Math.min(right[i+1],a[i]);    
        }
        
        int answer = 2;
        
        for(int i = 1;i+1<n;i++){
            if(left[i-1]<a[i] && right[i+1]<a[i]){
                continue;
            }    
            answer++;
        }
        
        return answer;
    }
}