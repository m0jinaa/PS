import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int n, answer;
        int first, last;

        int[] name = new int[18];
        int firstNameGroup;
        
        while(true){
            n = Integer.parseInt(br.readLine());

            if(n == 0){
                break;
            }

            Arrays.fill(name,0);
            
            for(int i = 0;i<n;i++){
                st = new StringTokenizer(br.readLine()," ");

                first = st.nextToken().charAt(0)-'A';
                last = st.nextToken().charAt(0)-'A';

                name[last] |= (1<<first);    
            }

            answer = n;
            
            for(int lastNameGroup = 0;lastNameGroup<(1<<18);lastNameGroup++){
                
                firstNameGroup = 0;

                for(int c = 0;c<18;c++){
                    if((lastNameGroup & (1<<c))!=0){
                        continue;
                    }
                    firstNameGroup |= name[c];
                }

                answer = Math.min(answer,Integer.bitCount(firstNameGroup)+Integer.bitCount(lastNameGroup));
            }

            sb.append(answer).append("\n");
        }

        System.out.print(sb.toString());
    }
}