import java.util.Scanner;

public  class matrixsum2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         int[][] a = new int[2][2];
            int[][] b = new int[2][2];
           int[][] sum= new int[2][2];
        System.out.println("enter array 1 element:");
       for (int i=0; i<2; i++){
        for(int j=0; j<2; j++){
             System.out.print("enter array "+i+" "+j +":");
            a[i][j] = sc.nextInt();
           
       }
    }
     System.out.println("enter array 2 element:");
    for (int i=0; i<2; i++){
        for(int j=0; j<2; j++){
              System.out.print("enter array "+i+" "+j+":");
           b[i][j] = sc.nextInt();
        }}
     for(int i=0;i<2; i++){
        for(int j=0; j<2; j++){
System.out.println("matrix 1:" +a[i][j] +"\t");
        }
     }
        for(int i=0;i<2; i++){
        for(int j=0; j<2; j++){
System.out.println("matrix 2:" +b[i][j]);
        }
     }
      for(int i=0; i<2; i++){
        for(int j=0; j<2; j++){
            sum[i][j] = a[i][j] + b[i][j];
        }
    }
      System.out.println("sum of mattrix:" );
        for(int i=0; i<2; i++){
            for(int j=0; j<2; j++){
              
                System.out.println(sum[i][j] +"\t");
            }  System.out.println( );
        }
      }

    }
    

