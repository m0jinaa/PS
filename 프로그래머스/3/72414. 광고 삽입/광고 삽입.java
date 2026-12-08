class Solution {
    public int convertTime(String input){
        String[] time = input.split(":");
        
        int h = Integer.parseInt(time[0]);
        int m = Integer.parseInt(time[1]);
        int s = Integer.parseInt(time[2]);
        
        int t = h*60*60+m*60+s;
        
        return t;
    }
    
    public String solution(String play_time, String adv_time, String[] logs) {
        // 영상 전체 길이
        int total = convertTime(play_time)+1;
        
        // 광고 길이
        int adTime = convertTime(adv_time);
        
        // 시청 증감 표시용
        long[] logRecord = new long[total];
        
        // 누적 시청시간 표시용
        long[] timeLine = new long[total];
        
        String startTime;
        String endTime;
        int s,e;
        
        String[] time;
        
        for(String log : logs){
            time = log.split("-");
            
            startTime = time[0];
            endTime = time[1];
            
            // 초단위로 변환
            s = convertTime(startTime);
            e = convertTime(endTime);
            
            // 증감 표시
            logRecord[s]++;
            logRecord[e]--;
        }
        
        // 현 시점에서 보고있는 시청자 수
        long w = 0;
        
        for(int i = 0;i<total;i++){
            w += logRecord[i];
            
            // 누적 표시
            timeLine[i] = ((i>0)?timeLine[i-1]:0)+w;
        }
        
        // 광고 시작 시간
        int target = -1;
        
        // 구간 최대 누적 재생시간
        long max = 0;
        
        long t;
        
        for(int i = 0;i+adTime<total;i++){
            
            //구간 누적 재생시간
            t = timeLine[i+adTime-1] - (i == 0 ? 0 : timeLine[i-1]);
            
            if(t > max){
                target = i;
                max = t;
            }
        }
        
        // 광고 시작 시간 시분초 형태로 변환
        int hour = target/3600;
        
        target %= 3600;
        int min = target/60;
        
        target %= 60;
        int sec = target;
        
        String answer = String.format("%02d:%02d:%02d",hour,min,sec);
        
        return answer;
        
    }
}