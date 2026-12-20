class Solution {
    class Word{
        Word[] next;
        boolean end;
        int cnt;
        
        public Word(){
            next = new Word[26];
            end = false;
            cnt = 0;
        }
        
        public void add(char[] w, int x){
            int n = w.length;
            
            this.cnt = this.cnt+1;
            if(x == n){
                this.end = true;
            }
            else{
                int ind = w[x]-'a';
    
                if(this.next[ind] == null){
                    this.next[ind] = new Word();
                }
                
                this.next[ind].add(w,x+1);
            }
        }
        
        public int get(char[] w, int x){
            if(this.cnt == 1 || x == w.length){
                return  0;
            }
            else{
                int ind = w[x]-'a';
                
                return this.next[ind].get(w,x+1)+1;
            }
        }
    }
    public int solution(String[] words) {
        // 트라이 구조 활용
        
        Word dict = new Word();
        
        int n = words.length;
        
        char[][] wordList = new char[n][];
        
        for(int i = 0;i<n;i++){
            wordList[i] = words[i].toCharArray();
            
            dict.add(wordList[i],0);
        }
        
        int answer = 0;
        int c;
        
        for(int i = 0;i<n;i++){
            c = dict.get(wordList[i],0);
            answer+=c;
        }
        
        return answer;
    }
}