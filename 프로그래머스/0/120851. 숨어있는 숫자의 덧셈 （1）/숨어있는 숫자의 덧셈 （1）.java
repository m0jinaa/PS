class Solution {
    public int solution(String my_string) {
        char[] numbers = my_string.replaceAll("[^0-9]+","").toCharArray();
        
        int answer = 0;
        
        for(int c : numbers){
            answer+=c-'0';
        }
        
        return answer;
        
    }
}