import java.util.*;

public class random {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    Random rand  = new Random();
    int randomnum = rand.nextInt(1,101);
    int count = 0;
       
    while(true)
    {
         System.out.println("Enter your guess:");
        int guess = sc.nextInt(); 
        count++;
        
        if(guess  > randomnum){
             System.out.println("lower :");
        }
        if(guess  < randomnum){
            System.out.println("higher:");
        }

        if(guess  == randomnum){
        System.out.println(+guess +"  is the correct guess ");
        System.out.println("you guessed the correct number at : " +count + "  guess");
        break;
        
    }

    }}
    
}
