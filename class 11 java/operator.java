public class operator{
    public static void main(String[] args){
       int a = 10; //assignment operator
       int b = 20; //assignment operator

       if(a==b){       //relational operator
        System.out.println("a is equal to b"); 
       }else{
        System.out.println("a is not equal to b");
       }
       
       //bitwise operatr
       
       System.out.println("bitwise AND:"  +(a&b));
       System.out.println("bitwise or:"  +(a|b));
       System.out.println("bitwise xor:"  +(a^b));
       System.out.println("bitwise xnor:"  +~(a));

       // another assignment operator
       a+=b; //a = a + b;
       System.out.println(" assignment operator to add:" +a );
       b -=a; //a = a - b;
        System.out.println(" assignment operator to subtract:" +b );
       a /= b;
       System.out.println(" assignment operator to divide:" +a );

       //unary operator
       a++; //increment
       a--; //decrement
       System.out.println(" increment:" +a );
        System.out.println(" decrement:" +b);



        int c = 10;
        int d = 12;
        int e = 25;
        //logical operator 
        if((c>d && c>e)){   // logical AND operator
            System.out.println(+c +" is greater number");
        }
        if(d>c && d>e){
             System.out.println(+d +"  is greater number");
        }else{
            System.out.println(+e +"  is greater number");
        }
        
       int num1=15;
       int num2=30;
       // arithematic operator

       System.out.println("sum of two number: " +(num1 + num2));
       System.out.println("difference of two number: " +(num2 - num1));
       System.out.println("multiplication of two number: " +(num1 * num2));
       System.out.println("division of two number: " +(num2 / num1));
       System.out.println("remainder of two number: " +(num2 % num1));


        
       }

    }
