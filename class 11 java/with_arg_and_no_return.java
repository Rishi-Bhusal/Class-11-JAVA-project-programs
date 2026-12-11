class example{
    void display(int a , int b)
    {
        int sum = a+b;
        System.out.println("sum = " +sum);
    }
}

public class with_arg_and_no_return {
    public static void main(String[] args){
example e = new example();
e.display(23, 34);

    }
    
}
