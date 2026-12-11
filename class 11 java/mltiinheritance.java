class grandparent{
    void displaygp(){

   
    System.out.println("this is grandparent class");
} }
class parent extends grandparent{
    void displayp(){
        System.out.println("this is parent class");
    }
}
class child extends parent{
    void displayc(){
        System.out.println("this is child class");
    }
}


public class mltiinheritance {
    public static void main(String[] args)
    {
child c =  new child();
c.displaygp();
c.displayp();
c.displayc();
    }
    
}
