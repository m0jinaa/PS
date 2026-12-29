import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws Exception{
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    StringBuilder sb = new StringBuilder();
	    
	    int tc = Integer.parseInt(br.readLine());
	    
	    String word;
	    int n;
	    
	    while(tc-->0){
	        word = br.readLine();
	        
	        n = word.length();
	    
	        sb.append(word.substring(0,n-2)).append("i\n");
	    }
	    
	    System.out.print(sb.toString());
	}
}