import java.util.*;

public class leftandrightshift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter any two number");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.err.println(num1 >> num2);// right shift
        System.out.println(num1 >> num2);// right shift
        System.out.println(num1 << num2);// left shift
        System.out.println(num1 << num2);// left shift
    }
}
