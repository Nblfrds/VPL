import java.text.DecimalFormat;
import java.util.Scanner;

public class Topic7A1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        DecimalFormat f = new DecimalFormat("0.0");
        int respondent = scan.nextInt();
        int NumOfCase = 1;

        while (respondent!=0) {
            int [][] memory = new int [respondent][6];
            for (int i = 0; i <respondent; i++){
                for(int j = 0; j<6; j++){
                    memory[i][j]= scan.nextInt();
                }
            }
            double[] averages = new double[6];
            double maxAverages = -1;
            int hardestCourse = 1;

            for(int i = 0; i<6;i++){
                int sum = 0;
                for(int j = 0; j < respondent; j++){
                    sum+= memory[j][i];
                }
                averages[i]= (double)sum/respondent;

                if(averages[i]>maxAverages){
                    maxAverages = averages[i];
                    hardestCourse = i + 1;
                }
            }

            System.out.println("Case #" + NumOfCase + ": Course " + hardestCourse);
            for(int i = 0; i < 6; i++){
                System.out.println("Course " + (i + 1) + ": " + f.format(averages[i]));
            }

            NumOfCase++;
            respondent = scan.nextInt();
        }
        scan.close();
    }
}
