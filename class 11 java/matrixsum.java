public  class matrixsum {
    public static void main(String[] args){
        int[][] arr = {{1,2},{3,4}};
        int[][] arr2 = {{5,6}, {7,8}};

      int sum[][]= new int[2][2];
      for(int i=0; i<2; i++){
        for(int j=0; j<2; j++){
            sum[i][j] = arr[i][j] + arr2[i][j];
        }
    }
        for(int i=0; i<2; i++){
            for(int j=0; j<2; j++){
                System.out.println("sum of mattrix:" +sum[i][j]);
            }
        }
      }

    }
    

