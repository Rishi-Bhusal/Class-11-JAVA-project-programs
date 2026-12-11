// write program to seperate age group

import java.util.Scanner;

public class ifelseif5{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter your age to check age catagory:");
int age = sc.nextInt();
if( age < 6 ){
    System.out.println("Infants");

}else if(age < 5 && age < 13 ){
     System.out.println("children");
}else if( age > 12 && age < 17){
     System.out.println("teenagers:");
} else if( age > 17 && age < 36){
     System.out.println("adults:");
} else if( age > 36 && age < 60){
     System.out.println("middle aged adults:");
} else if( age > 60 ){
     System.out.println("senior citizens:");
}
    }}