package arrays;

public class diagonal {
    public static int printdiagonalSum(int matrix[][]){
        int sum = 0;
       // for(int i = 0;i<matrix.length;i++){
         //   //primary diagonal
           // sum+=matrix[i][i];
            ////secondary diagonal
            //if(i!=matrix.length-1-i){
              //  sum+=matrix[i][matrix.length-1-i];
            //}
        //}
        //return sum;
   //optimized approach}
   
        for(int i = 0;i<matrix.length;i++){
            //primary diagonal
            sum+=matrix[i][i];
            //secondary diagonal
            if(i !=matrix.length-1-i)
                sum+=matrix[i][matrix.length-i-1];
            
        }
        return sum;
    }
    public static boolean staircaseseaarch(int matrix[][],int key){
        int row = 0;
        int col = matrix.length-1;
        while(row <matrix.length&&col>=0){
            if(matrix[row][col]==key){
                System.out.println("key found at index: " + row + "," + col);
                return true;
            }
            else if (key<matrix[row][col]){
                col--;
            }
            else{
                row++;
            }
        }
        System.out.println("key not found");
        return false;



    }
    public static void main(String args[]){
        int matrix [][]= {{1,2,3},
                          {4,5,6},
                          {7,8,9}};
                          int key = 8;
                          staircaseseaarch(matrix,key);
     //   System.out.println("The sum of the diagonal elements is: "+printdiagonalSum(matrix));
    }
}
