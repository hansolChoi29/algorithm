// 1 3 5 7 9 7 5 3 1

import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        
        int n = Integer.parseInt(br.readLine());
        int max = 2 * n - 1;
        
        for(int i = 1; i <= max; i += 2){
            System.out.println(" ".repeat((max - i) / 2) + "*".repeat(i));
        }
        
        for(int i = max - 2; i >= 1; i -= 2){
            System.out.println(" ".repeat((max - i) / 2) + "*".repeat(i));
        }
    }
}