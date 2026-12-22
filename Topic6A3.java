import java.util.Scanner;

public class Topic6A3 {
    public static void main (String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int n = scan.nextInt();
        int[] list = new int[n];
        
        for(int i=0; i<n; i++){
            list[i]=scan.nextInt();
        }
        
        int leftshifted = scan.nextInt();
        
        for(int k = 0; k<leftshifted; k++){
            int first = list[0];
            for(int i = 0; i <n-1 ;i++){
                list[i]=list[i+1];
            }
            list[n-1]=first;
        }
        
        System.out.print("Shifted Array: ");
        for(int i = 0; i<n; i++){
            System.out.print(list[i]+" ");
        }
        System.out.println();
        
        int maxIndex = 0; int minIndex = 0;
        for(int i = 1; i < n ; i++){
            if(list[i]>list[maxIndex])maxIndex=i;
            if(list[i]<list[minIndex])minIndex=i;
        }
        System.out.println("Maximum Value: "+list[maxIndex]+ "(index "+maxIndex+")");
        System.out.println("Minimum Value: "+list[minIndex]+ "(index "+minIndex+")");
    }
}
