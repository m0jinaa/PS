class Solution {
    public boolean checkDigit(int x){
        while(x>0){
            if(x%10 == 3){
                return false;
            }
            x/=10;
        }
        
        return true;
    }
    
    public int solution(int n) {
        
        int num = 0;
        
        while(n-->0){
            num++;
            while(num%3 == 0 || !checkDigit(num)){
                num++;
            } 
        }
        
        return num;
    }
}