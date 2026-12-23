import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        char[] input = br.readLine().toCharArray();
        
        for(char c : input){
            sb.append(c).append("\n");
        }
        
        System.out.print(sb.toString());
    }
}