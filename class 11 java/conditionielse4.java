//rite a program to input a number and check whether it is divisible by 5 or not.
import java.util.Scanner;

public class conditionielse4{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter number:");
int num = sc.nextInt();
if( num %5==0){
    System.out.println("number is divisible by 5:");

}else{
     System.out.println("number is not divisible by 5:");
}
    }}