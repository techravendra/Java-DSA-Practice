package arrays ;
import java.util.*;
public class matrices{
    public static int largest(int matrix [][],int key){
        int largest = matrix[0][0];
        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(matrix[i][j]>largest){
                    largest = matrix[i][j];
                }
            }
        }
        if(largest == key) {
            System.out.println("The largest element in the matrix is equal to the key: " + key);
        } else {
            System.out.println("The largest element in the matrix is not equal to the key: " + key);
            
        }
        return largest;
        
    }
    public static boolean Searching(int matrix [][],int key){
        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(matrix[i][j]==key) {
                    System.out.println("Key found at position (" + i + ", " + j + ")");
                    return true;
                }
            }
        }
        System.out.println("Key not found in the matrix.");

        return false;
    }
    
    public static  void main(String args[]){
        int matrix[][]= new int [3][3];
    int n = matrix.length; int m = matrix[0].length;

     Scanner sc = new Scanner (System.in); 
        for(int i = 0;i<n;i++){
            for(int j= 0;j<m;j++){
            matrix[i][j]= sc.nextInt();
        }
    }
    //output
    for(int i = 0;i<n;i++){
        for(int j= 0;j<m;j++){
            System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
    }
    Searching(matrix,9
        
    );
    int max = largest(matrix, 9);
    System.out.println("Largest element in the matrix is: " + max);
    }
}