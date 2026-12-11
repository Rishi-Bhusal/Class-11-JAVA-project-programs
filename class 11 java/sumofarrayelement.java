import java.util.Scanner;

public class sumofarrayelement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int i;
        int sum=0;
        int[] arr = new int[4];
        System.out.print("enter array element:");
        for(i = 0; i<4; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("sum of  array element:");
        for( i =0; i<4; i++){
            sum = sum+arr[i];
            
        }
        System.out.println(sum);
    }
    
}
