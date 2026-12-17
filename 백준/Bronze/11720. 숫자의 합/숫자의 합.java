import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = sc.next();
        
        int[] arr = new int[n];
        
        for(int i = 0; i < n; i++){
            arr[i] = str.charAt(i) - '0';
        }
        
        int sum = 0;
        
        for(int i = 0; i < n; i++){
            sum = sum + arr[i];
        }
        
        System.out.println(sum);
    }
}