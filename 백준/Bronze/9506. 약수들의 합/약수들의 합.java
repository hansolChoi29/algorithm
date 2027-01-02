import java.io.*;
import java.util.StringTokenizer;

class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(
        new InputStreamReader(System.in)
        );
        
        while(true){
            int N = Integer.parseInt(br.readLine());
            
            if(N == -1){
                break;
            }
            
            int[] arr = new int[N];
        
            for(int i = 1; i < N; i++){
                if(N % i == 0){
                    arr[i] = i;
                }
            }
        
            int sum = 0;
            for(int i = 0; i < N; i++){
                sum += arr[i];
            }
        
            if(sum == N){
                System.out.print(N + " = ");
        
                for(int i = 1; i < N; i++){
                    if(arr[i] != 0){
                        if(i != 1){
                            System.out.print(" + ");
                        }
                        System.out.print(arr[i]);
                    }    
                }
                System.out.println();
            }else{
                System.out.println(N + " is NOT perfect.");
            }
        }
    }
}