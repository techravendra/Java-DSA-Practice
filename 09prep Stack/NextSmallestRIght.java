//next smller right

    public static void main (String args[]){
        int arr[] = {2,1,5,6,2,3};
        Stack<Integer> s = new Stack <>();
        int nextSmaller[] = new int[arr.length];

        for(int i = arr.length-1;i>=0;i--){//backword apporach
           //1while
           while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
            s.pop();
           }
           
           //2 if else
            if(s.isEmpty()){
                nextSmaller[i] = -1;

            }else{
                nextSmaller[i] = arr[s.peek()];
            }

            //3 push in s
            s.push(i);
        }
        for(int i = 0;i<nextSmaller.length;i++){
            System.out.print(nextSmaller[i]+" ");

        }System.out.println();
    }
