import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        
        int min = sc.nextInt();
        int max = min;
        
        for(int i = 1; i < N; i++){
            int A = sc.nextInt();
            max = Math.max(max, A);
            min = Math.min(min, A);
        }
        
        System.out.println(min + " " + max);
    }
}