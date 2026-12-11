import java.util.*;

public class swaping {
    public static void main(String[] args){
        int a;
        int b;
       
       
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter a:");
            a = sc.nextInt();
            System.out.println("enter b:");
             b = sc.nextInt();
        }
          
         System.out.println("the value before swapping:\n" + " a = " +a + " \n b = " +b );
        System.out.println("After swapping:");
        
        a = a+b;
        b=a-b;
        a=a-b;
       
        
        
        
        
        System.out.println("\n" + " a = " +a + " \n b = " +b );

    }
}
