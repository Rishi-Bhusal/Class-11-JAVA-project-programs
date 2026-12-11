import java.util.Arrays;

public class deepequalarray {
     public static void main(String[] args){
        String[] stu1 = {"Aam", "hari"};
        String[] stu2 = {"Aam", "hari"};
        String[] stu3 = {"Ram", "hari"};
        System.out.println(Arrays.deepEquals(stu1,stu2));
        System.out.println(Arrays.deepEquals(stu3,stu2));
        
    }
}
