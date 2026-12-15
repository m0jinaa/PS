import java.util.*;

class Solution {
    int[] delivery, pickup;
    
    void check(int index, int c){
        int r = c;
        int ind = index;
        
        while(ind>=0 && r>0){
            if(delivery[ind]<=r){
                r-=delivery[ind];
                delivery[ind--] = 0;
            }
            else{
                delivery[ind]-=r;
                r = 0;
            }
        }
        
        r = c;
        ind = index;
        
        while(ind>=0 && r>0){
            if(pickup[ind]<=r){
                r-=pickup[ind];
                pickup[ind--] = 0;
            }
            else{
                pickup[ind]-=r;
                r = 0;
            }
        }
    }
    public long solution(int cap, int n, int[] deliveries, int[] pickups) {
        
        long answer = 0;
        
        delivery = deliveries;
        pickup = pickups;
        
        int ind = n-1;
        
        while(ind>=0){
            if(delivery[ind] == 0 && pickup[ind] == 0){
                ind--;
                continue;
            }
            
            answer += 2*(ind+1);
            
            check(ind,cap);                
        }
        
        return answer;
    }
}