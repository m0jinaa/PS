class Solution {
    public int[] solution(int[] arr, int[] query) {
        int n = arr.length;
        
        int s = 0;
        int e = n-1;
        
        int q = query.length;
        
        int x;
        
        for(int i = 0;i<q;i++){
            x = query[i];
            
            if(i%2 == 0){
                e = s+x;    
            }else{
                s +=x;
            }
        }
        
        int l = e-s+1;
        
        int[] answer = new int[l];
        
        for(int i = 0;i<l;i++){
            answer[i] = arr[s+i];
        }
        
        return answer;
    }
}