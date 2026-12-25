import java.util.*;
public class NextGreaterLeft {
    public static void main(String args[]){
        int arr[] = {8,9,10,11,5};
        Stack<Integer> s = new Stack <>();
        int nextGreater[] = new int[arr.length];

        for(int i = 0 ;i<arr.length;i++){//forward approach
           //1while
           while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
            s.pop();
           }
           
           //2 if else
            if(s.isEmpty()){
                nextGreater[i] = -1;

            }else{
                nextGreater[i] = arr[s.peek()];
            }

            //3 push in s
            s.push(i);
        }
        for(int i = 0;i<nextGreater.length;i++){
            System.out.print(nextGreater[i]+" ");

        }System.out.println();
}
}
