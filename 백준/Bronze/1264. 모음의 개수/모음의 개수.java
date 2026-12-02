import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner  sc = new Scanner(System.in);
        
        while(true){
            String str = sc.nextLine();
            int count = 0;
            
            if(str.equals("#")){
                break;
            }
            
            str = str.toUpperCase();
            
            for(int i = 0; i < str.length(); i++){
                char c = str.charAt(i);
                
                if("AEIOU".indexOf(c) != -1){
                    count++;
                }
            }
        
            System.out.println(count);
        }
    }
}