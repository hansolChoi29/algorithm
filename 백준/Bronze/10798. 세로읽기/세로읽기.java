import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        
        String[] arr = new String[5];
        
        for(int i = 0; i < 5; i++){
           arr[i] = br.readLine();
        }
        
        for(int j = 0; j < 15; j++){
            for(int i = 0; i < 5; i++){
                if(j < arr[i].length()){
                    System.out.print(arr[i].charAt(j));
                }
            }
        }
    }
}