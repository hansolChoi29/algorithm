import java.io.*;
import java.util.StringTokenizer;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        
        boolean[][] paper = new boolean[100][100];
        int n = Integer.parseInt(br.readLine());
        int count = 0;
        
        for(int i = 0; i < n; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            
            for(int a = x; a < x + 10; a++){
                for (int b = y; b < y + 10; b++) {
                    paper[b][a] = true;
                }
            }
        }
        
        for(int i = 0; i < paper.length; i++){
            for(int j = 0; j < paper[i].length; j++){
                if(paper[i][j] == true){
                    count++;
                }
            }
        }
        
        System.out.println(count);
    }
}