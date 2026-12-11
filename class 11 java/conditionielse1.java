//Write a program to input a student's marks and check whether the student has passed or failed. (Pass marks: 40)
import java.util.Scanner;

public class conditionielse1{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter your mark:");
int mark = sc.nextInt();
if ( mark >= 40){
    System.out.println("pass");
}else{
    System.out.println("fail");
}
    }
}
