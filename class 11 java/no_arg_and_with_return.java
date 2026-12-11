class example{
    int display(){
        return 100;
    }
}
public class no_arg_and_with_return{
    public static void main(String[] args){
       example e= new example();
       
        e.display();
         int number =  e.display();
        System.out.println("number = "+number);
    }
}