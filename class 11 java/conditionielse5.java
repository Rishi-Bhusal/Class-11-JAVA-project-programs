//Write a program to input the cost price and selling price of an item and check whether there is a profit or loss. If both are equal, display "No Profit No Loss".

import java.util.Scanner;

public class conditionielse5{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("enter costprice:");
int costprice = sc.nextInt();
System.out.println("enter costprice:");
int sellingprice = sc.nextInt();
if(sellingprice>costprice){
    System.out.println("profit "+(sellingprice - costprice));

}else{
 System.out.println("loss "+(sellingprice - costprice));
}
    }}