import java.util.Stack;

public class NextSmallerLeft {
    public static void main (String args[]){
        int arr[] = {6,8,0,1,3};
        Stack<Integer> s = new Stack <>();
        int nsl[] = new int[arr.length];

        for(int i =0;i<arr.length;i++){
           //1while
           while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
            s.pop();
           }
           
           //2 if else
            if(s.isEmpty()){
                nsl[i] = -1;

            }else{
                nsl[i] = arr[s.peek()];
            }

            //3 push in s
            s.push(i);
        }
        for(int i = 0;i<nsl.length;i++){
            System.out.print(nsl[i]+" ");

        }System.out.println();
    }

}
