
//Write a program to input a number and check whether it is positive, negative, or zero.

import java.util.Scanner;

public class ifelseif1{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter any number:");
int num = sc.nextInt();
if( num > 0 ){
    System.out.println("number is positive:");

}else if(num < 0 ){
     System.out.println("number is negative:");
}else if( num == 0){
     System.out.println("number is zero:");
} else{
     System.out.println("enter only nuumber either positive , negative and zero:");
}
    }}