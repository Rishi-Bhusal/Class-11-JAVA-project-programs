//Write a program to input an integer and check whether it is even or odd.


import java.util.Scanner;

public class conditionielse2{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter your number to check:");
int num = sc.nextInt();
if( num % 2==0){
    System.out.println("even:");

}else{
     System.out.println("odd:");
}
    }}