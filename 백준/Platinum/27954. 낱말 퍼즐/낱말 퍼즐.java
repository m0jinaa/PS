import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	static char[][] map;
	static int n;
	static int m;
	static void flipVertical(int a, int b, int c, int d) {
		char temp = 0;
		for(int j = b;j<=d;j++) {
			for(int i = a;i<=(a+c)/2;i++) {
				temp = map[i][j];
				map[i][j] = map[a+c-i][j];
				map[a+c-i][j] = temp;
			}
		}
	}
	static void flipHorizontal(int a, int b, int c, int d) {
		char temp = 0;
		for(int i = a;i<=c;i++) {
			for(int j = b;j<=(b+d)/2;j++) {
				temp = map[i][j];
				map[i][j] = map[i][b+d-j];
				map[i][b+d-j] = temp;
			}
		}
	}
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st = new StringTokenizer(br.readLine()," ");
		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		int q = Integer.parseInt(st.nextToken());
		
		map = new char[n][m];
		for(int i = 0;i<n;i++) {
			map[i] = br.readLine().toCharArray();
		}
		int o,x,y;
		while(q-->0) {
			st = new StringTokenizer(br.readLine()," ");
			o = Integer.parseInt(st.nextToken());
			switch(o) {
			case 1:
				x = Integer.parseInt(st.nextToken());
				y = Integer.parseInt(st.nextToken());
				
				flipHorizontal(0, 0, x-1, y-1);
				flipVertical(0, 0, x-1, y-1);
				
				flipHorizontal(0, y, x-1, m-1);
				flipVertical(0, y, x-1, m-1);

				flipHorizontal(x, 0, n-1, y-1);
				flipVertical(x, 0, n-1, y-1);
				
				flipHorizontal(x, y, n-1, m-1);
				flipVertical(x, y, n-1, m-1);

				break;
			case 2:
				for(int i = 0;i<n;i++) {
					for(int j = 0;j<m;j++) {
						sb.append(map[i][j]);
					}
					sb.append("\n");
				}
				break;
				
			}
		}
		System.out.print(sb);
	}
}
