import java.util.*;
public class ArraysCC {
  //  public static int linearSearch(int numbers[],int key){
       // for (int i =0;i<numbers.length;i++){
      //      if(numbers[i]==key){
        //        return i;
          //  }
    
    //    return -1;
    
    //}
      //  public static void main(String args[]){
        //int numbers[]= {2,4,6,8,10,12,14,16};
        //int key = 14;
        //int index = linearSearch(numbers,key);
        //if (index==-1){
         //   System.out.println("NOT FOUND");
        //} else{
          //  System.out.println("key is at index:"+index);
        //}
    //}
//}
    
public static int getLargest(int numbers[]){
    int largest = Integer.MIN_VALUE; //-infinity

    for(int i = 0;i<numbers.length;i++){
        if(largest<numbers [i] ) {
            largest = numbers [i];
        }
    }
    return largest;
}
public static void main(String args[]){
    int numbers [] = { 1,2,3,4,5,6,7};
    System.out.println("largest value is:"+getLargest(numbers));
}

}