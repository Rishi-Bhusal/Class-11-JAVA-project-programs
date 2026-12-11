class example{
    int display( int a, int b){
      
        return a + b;
    }
}

public class with_arg_and_with_return {
    public static void main(String[] args){
       example c = new example();
int result = c.display(40,59);
System.out.println("sum = " +result);
    }
    
}
