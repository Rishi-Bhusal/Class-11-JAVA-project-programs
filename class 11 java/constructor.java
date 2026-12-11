// area of rectangle using parameterize constructor

 class constructor1{
    int length;
    int breadth;
    constructor1(int l, int b){
        length = l;
        breadth = b;
       
    }
 void display(){
     int area = length*breadth;
    System.out.println("area of rectangle is= " +area);
 }
 } 
 public class constructor{
 public static void main(String[] args){
    constructor1 c1 = new constructor1(3,5);
    c1.display();
     }
 }

