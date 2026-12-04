import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean[] arr = new boolean[42];
        int count = 0;
        
        for(int i = 0; i < 10; i++){
            int A = sc.nextInt();
            int n = A % 42;

            if(arr[n] == false){
                arr[n] = true;
                count++;
            }
        }

        System.out.println(count);
    }
}