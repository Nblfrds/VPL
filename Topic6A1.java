import java.util.Scanner;
import java.util.ArrayList;

public class Topic6A1 {
    public static boolean isPrime(int num){
        if(num<=1) return false;
        if(num==2 || num==3) return true;       
        if(num%2==0 || num%3==0) return false;
        for(int i=5; i*i<=num; i+=6){
            if(num%i==0 || num%(i+2)==0) return false;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int [] list = new int[n];
        ArrayList<Integer> arr = new ArrayList<>();

        for (int num : list){
            num = scan.nextInt();
                if(isPrime(num)){
                    arr.add(num);
                }
        }
        for (int num : arr){
            System.out.print(num + " ");
        }
    }
}
