import java.util.Arrays;
public class copyofarray {
    public static void main(String[] args){
        int[] a1 = {1,2,3,4};
        int[] a2 = Arrays.copyOf(a1,a1.length);
        System.out.println(Arrays.toString(a1));
        System.out.println(Arrays.toString(a2));

    }
    
}
