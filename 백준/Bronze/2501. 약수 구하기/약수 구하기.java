import java.io.*;
import java.util.StringTokenizer;


class Main{

    public static void main(String[] args)throws IOException{

        // 어떤 자연수 p와 q가 있을때, p를 q로 나누었을때 나머지가 0이면 q는 p의 약수다

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)
    );
    StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int count = 0;

        for(int i = 1; i <= N; i++){
            if(N % i == 0){
                count++;

                if(count == K){
                    System.out.println(i);
                    return;
                }
            }
        }
        System.out.println(0);
    }
}