import java.util.Scanner;

public class conditionie{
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
