//Write a program to input the number of electricity units consumed and calculate the bill using these rates:
import java.util.Scanner;

public class ifelseif4{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter  bill unit: ");
int unit = sc.nextInt();
;
if(unit >= 0 && unit <=50 ){
    System.out.println("Rs. 5 per unit");

}else if(unit >= 51 && unit <=100 ){
     System.out.println("Rs. 7 per unit");
}else if(unit >= 101 && unit <=200 ){
     System.out.println("Rs. 10 per unit");
} else if(unit > 200 ){
     System.out.println("Rs. 15 per unit:");
} else {
    System.out.println("invalid enter!!");
}
    }}