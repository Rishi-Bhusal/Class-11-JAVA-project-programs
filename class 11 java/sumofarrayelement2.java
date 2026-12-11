import java.util.Scanner;

public class sumofarrayelement2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int i;
        int sum=0;
        System.out.print("enter the no. of row:");
        int row = sc.nextInt();
        int[] arr = new int[row];

        System.out.print("enter array element:");
        for(i = 0; i<row; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("sum of  array element:");
        for( i =0; i<row; i++){
            sum = sum+arr[i];
            
        }
        System.out.println(sum);
    }
    
}