//Write a program to input marks and display the grade:

import java.util.Scanner;

public class ifelseif3{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter  number of a,b and c:");
int nepali = sc.nextInt();
int science = sc.nextInt();
int cpp = sc.nextInt();
int total =  nepali + science+ cpp;
float perc = total*100/300;
if(perc < 90 ){
    System.out.println("A+");

}else if(perc < 80 && perc >= 89 ){
     System.out.println("A:");
}else if(perc < 70 && perc >= 79 ){
     System.out.println("B:");
} else if(perc < 60 && perc >= 69 ){
     System.out.println("C:");
} else if(perc < 40 && perc >= 59 ){
System.out.println("D:");
}else{
    System.out.println("Fail:");
}
    }}