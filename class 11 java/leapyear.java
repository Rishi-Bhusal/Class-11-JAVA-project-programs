import java.util.*;

public class leapyear{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter year"); 
        int year = sc.nextInt();
        String var3 =  (year % 4 == 0) &&  (year % 100 != 0) ? "leap year" : "not leap year";
        System.out.println(var3); 
    }
}