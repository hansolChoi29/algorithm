import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        String[] grades = {"A+", "A0", "B+", "B0", "C+", "C0", "D+", "D0", "F"};
        double[] scores = {4.5, 4.0, 3.5, 3.0, 2.5, 2.0, 1.5, 1.0, 0.0};

        double totalScore = 0;
        double totalCredit = 0;

        for(int i = 0; i < 20; i++){
            String[] input = br.readLine().split(" ");

            double credit = Double.parseDouble(input[1]);
            String grade = input[2];

            for(int j = 0; j < grades.length; j++){
                if(grades[j].equals(grade)){
                    totalScore += credit * scores[j];
                    totalCredit += credit;
                    break;
                }
            }
        }

        System.out.println(totalScore / totalCredit);
    }
}