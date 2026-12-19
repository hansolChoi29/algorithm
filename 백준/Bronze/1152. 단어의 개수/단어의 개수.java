import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine(); 
        int count = 0;
        // 공백이면 무시
        // 맨앞 포함
        // 앞에 공백 포햠
        for(int i = 0; i < s.length(); i++){
            if(
                s.charAt(i) != ' ' && 
                (i == 0 || s.charAt(i - 1) == ' ')
              ){
                count++;
            }
        }
        
        System.out.println(count);
    }
}