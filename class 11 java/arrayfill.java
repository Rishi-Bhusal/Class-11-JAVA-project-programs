import java.util.Arrays;

public class arrayfill {
    public static void main(String[] args){
        String[] arr1 = {"apple", "ball", "cat"};
        Arrays.fill(arr1,"dog");
        for(String n:arr1){
            System.out.println(n);
        }
        System.out.println();

    }
    
}
