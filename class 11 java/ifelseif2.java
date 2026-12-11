//Write a program to input three numbers and display the greatest number.

import java.util.Scanner;

public class ifelseif2{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter  number of a,b and c:");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();
if( a > b && a>c ){
    System.out.println("a i greater:");

}else if(b > a && b > c ){
     System.out.println("b is greater:");
}else if( c > a && c > b){
     System.out.println("c is greater:");
} else{
     System.out.println("enter only nuumber:");
}
    }}