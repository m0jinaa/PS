class Solution {
    public int[] solution(int[] array) {
        
        
        int max = -1;
        int maxInd = -1;
        
        int n = array.length;
        
        for(int i = 0;i<n;i++){
            if(max<array[i]){
                max = array[i];
                maxInd = i;
            }
        }
        int[] answer = {max,maxInd};
        return answer;
    }
}