import  java .util.*;
public class pushBottom {
    public static void pushAtBottom(Stack<Integer> s,int data){
        if(s.isEmpty()){//if stack is empty than push the data directly than return 
            s.push(data);
            return;
        }
        int top = s.pop();//pop the top element and store it in a variable
        pushAtBottom(s,data);//recursively call the function until stack is empty
        s.push(top);//mtlb jab stack empty ho jaye to data push ho jayega and then top element ko push kar denge
    }
    public static void main(String args[]){
        Stack <Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        pushAtBottom(s,4);
        while(!s.isEmpty()){
            System.out.println(s.pop());
            
        }
    }
    
}
