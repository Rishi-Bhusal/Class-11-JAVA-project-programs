// write the java code to check whehter the number id dividible by 5 and 11 of not


import java.util.Scanner;

public class division {
   

   public static void main(String[] vars) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("enter number");
      int var2 = var1.nextInt();
      String var3 = (var2 % 5 == 0) && (var2 % 11 == 0) ? "divisable by 11 and 5" : " not divisable by 11 and 5";
      System.out.println(var3);
   }
}
