import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        int[] arr = new int[N];

        for(int n = 0; n < N; n++){
            arr[n] = n + 1;
        }

        int temp = 0;

        for(int n = 0; n < M; n++){
            int i = sc.nextInt();
            int j = sc.nextInt();

            temp = arr[i - 1];
            arr[i - 1] = arr[j - 1];
            arr[j - 1] = temp;
        }

        for(int n = 0; n < N; n++){
            System.out.print(arr[n] + " ");
        }
    }
}