//Write a program to input a person's age and check whether they are eligible to vote or not. (Minimum age: 18)

import java.util.Scanner;

public class conditionielse3{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter your age:");
int age = sc.nextInt();
if( age >= 18){
    System.out.println("eligible for vote:");

}else{
     System.out.println("not eligible for vote:");
}
    }}