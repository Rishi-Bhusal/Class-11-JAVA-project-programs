 
 import java.util.Scanner;
public class nestedif {
    public static void main(String[] args){
       
        
        Scanner sc =  new Scanner(System.in);
        System.out.println("enter the mark of 3 subject");
        int nep = sc.nextInt();
        int eng = sc.nextInt();
        int java = sc.nextInt();
        if(nep > 37 && eng >37 && java> 37){
        int total = nep + eng + java;
        
        float perc = total*100/300;
         
            if(perc >= 90){
                 System.out.println("A+ ");
            }
            else if(perc >= 80){
                  System.out.println("B+ ");
            }
            else if(perc >= 70){
                  System.out.println("B ");
            }
            else if(perc >= 60){
                  System.out.println("C ");
            }
            else {
                  System.out.println("D ");
            
            }
        }else{
           System.out.println("RESULT STATUS:  FAIL"); 
        }
        
        double nepGpa, engGpa, javaGpa;


if (nep >= 90) {
    nepGpa = 4.0;
} else if (nep >= 80) {
    nepGpa = 3.6;
} else if (nep >= 70) {
    nepGpa = 3.2;
} else if (nep >= 60) {
    nepGpa = 2.8;
} else if (nep >= 50) {
    nepGpa = 2.4;
} else if (nep >= 40) {
    nepGpa = 2.0;
} else if (nep >= 35) {
    nepGpa = 1.6;
} else {
    nepGpa = 0.0;
}


if (eng >= 90) {
    engGpa = 4.0;
} else if (eng >= 80) {
    engGpa = 3.6;
} else if (eng >= 70) {
    engGpa = 3.2;
} else if (eng >= 60) {
    engGpa = 2.8;
} else if (eng >= 50) {
    engGpa = 2.4;
} else if (eng >= 40) {
    engGpa = 2.0;
} else if (eng >= 35) {
    engGpa = 1.6;
} else {
    engGpa = 0.0;
}

if (java >= 90) {
    javaGpa = 4.0;
} else if (java >= 80) {
    javaGpa = 3.6;
} else if (java >= 70) {
    javaGpa = 3.2;
} else if (java >= 60) {
    javaGpa = 2.8;
} else if (java >= 50) {
    javaGpa = 2.4;
} else if (java >= 40) {
    javaGpa = 2.0;
} else if (java >= 35) {
    javaGpa = 1.6;
}
else{
 System.out.print("NG");
}
 

double gpa = (nepGpa + engGpa + javaGpa) / 3;

System.out.println("Your GPA = " + gpa);
        


    }
    
}
