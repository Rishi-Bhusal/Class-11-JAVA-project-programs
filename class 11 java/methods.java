import java.util.*;

public class methods{
 static void areaofcircle(){
    Scanner sc = new Scanner(System.in);
   
     System.out.println("enter a radius:  ");
     int radius = sc.nextInt();
      System.out.println("area of circle= "+(Math.PI*radius*radius));
 }
    public static void main(String[] args ){
       
        areaofcircle();
    }
}