import java.util.*;
import java.io.*;

public class Main {
    static Map<Character,String> charMap;
    static Set<String> messageSet;
    
    static void init(){
        charMap = new HashMap<>();
        messageSet = new HashSet<>();

        charMap.put('A',"4");
        charMap.put('B',"|3");
        charMap.put('C',"(");
        charMap.put('D',"|)");
        charMap.put('E',"3");
        charMap.put('F',"|=");
        charMap.put('G',"6");
        charMap.put('H',"#");
        charMap.put('I',"|");
        charMap.put('J',"_|");
        charMap.put('K',"|<");
        charMap.put('L',"|_");
        charMap.put('M',"|\\/|");
        charMap.put('N',"|\\|");
        charMap.put('O',"0");
        charMap.put('P',"|0");
        charMap.put('Q',"(,)");
        charMap.put('R',"|?");
        charMap.put('S',"5");
        charMap.put('T',"7");
        charMap.put('U',"|_|");
        charMap.put('V',"\\/");
        charMap.put('W',"\\/\\/");
        charMap.put('X',"><");
        charMap.put('Y',"-/");
        charMap.put('Z',"2");
        
        messageSet.add("4");
        messageSet.add("|3");
        messageSet.add("(");
        messageSet.add("|)");
        messageSet.add("3");
        messageSet.add("|=");
        messageSet.add("6");
        messageSet.add("#");
        messageSet.add("|");
        messageSet.add("_|");
        messageSet.add("|<");
        messageSet.add("|_");
        messageSet.add("|\\/|");
        messageSet.add("|\\|");
        messageSet.add("0");
        messageSet.add("|0");
        messageSet.add("(,)");
        messageSet.add("|?");
        messageSet.add("5");
        messageSet.add("7");
        messageSet.add("|_|");
        messageSet.add("\\/");
        messageSet.add("\\/\\/");
        messageSet.add("><");
        messageSet.add("-/");
        messageSet.add("2");
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        init();

        char[] text;

        char[] message;
        int n;
        String w;

        String input;
        
        while(true){
            input = br.readLine();

            if("end".equals(input)){
                break;
            }
            
            text = input.toCharArray();
            
            String target = " ";

            for(char c : text){
                target+=charMap.get(c);
            }

            message = target.toCharArray();

            n = message.length;

            int[] dp = new int[n];

            dp[0] = 1;

            for(int i = 0;i+1<n;i++){
                w = "";
                
                for(int j = 1;j<=4 && i+j<n;j++){
                    w+=message[i+j];

                    if(messageSet.contains(w)){
                        dp[i+j]+=dp[i];
                    }
                }
            }

            sb.append(dp[n-1]).append("\n");
        }
        
        System.out.println(sb.toString());
    }
}