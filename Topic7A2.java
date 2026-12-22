import java.text.DecimalFormat;
import java.util.Scanner;

public class Topic7A2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        DecimalFormat f = new DecimalFormat("0.0");
        int saleperson = scan.nextInt();
        int numproduct = scan.nextInt();

        int [][] memory = new int[saleperson][numproduct];

        for(int i=0; i<saleperson; i++){
            for(int j = 0; j < numproduct; j++){
                memory[i][j]= scan.nextInt();
            }
        }
        scan.close();
        
        int SPsales = -1;
        int topSP = 1;
        System.out.println("Salesperson Total Sales:");
        for(int i = 0; i< saleperson; i++){
            int sum = 0;
            for(int j = 0; j< numproduct; j++){
                sum+=memory[i][j];
            }
            System.out.println("Sp"+(i+1)+": "+sum);
            if(sum>SPsales){
                SPsales = sum;
                topSP = i + 1;
            }
        }
        int ProductSale = -1;
        int topProduct = 1;
        System.out.println("Product Total Sales:");
        for(int i = 0; i< numproduct; i++){
            int sum = 0;
            for(int j = 0; j< saleperson; j++){
                sum += memory[j][i];
            }
            System.out.println("Prod"+(i+1)+": "+sum);
            if(sum>ProductSale){
                ProductSale = sum;
                topProduct = i + 1;
            }
        }
        System.out.println();

        System.out.println("Top Salesperson: Sp" + topSP);
        System.out.println("Top Product: Prod" + topProduct);
    }
}
