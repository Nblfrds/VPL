import java.util.Scanner;

public class Topic6A2 {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);  

        int n = scan.nextInt();
        int [] arr = new int[13];

        for(int i = 0; i < n; i++){
            int day = scan.nextInt();
            int month = scan.nextInt();
            int year = scan.nextInt();

            if(month>=1 && month<=12){
                arr[month]++;
            }
        }
        String[] months = {" ","Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        for(int m = 1; m<=12; m++){
            System.out.print(months[m] + ":" );
                for(int i=0; i<arr[m]; i++){
                    System.out.print("*");
                }
            System.out.println();
        }
    }
}
