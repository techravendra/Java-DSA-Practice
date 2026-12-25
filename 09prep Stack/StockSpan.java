import java.util.*;
public class StockSpan {
    public static void stockSpan(int stock[],int span[]){//function to calculate the stock span
        Stack<Integer> s = new Stack<>();
        span[0] = 1;//first element ka span hamesha 1 hota hai
        s.push(0);//push the index of the first element in the stack

        for(int i = 1;i<stock.length;i++){
            int currPrice = stock[i];
            while(!s.isEmpty() && currPrice>=stock[s.peek()]){//mtlb jab tak stack empty na ho aur current price top element se bada ho tab tak pop karte raho
                s.pop();

            }
            if(s.isEmpty()){
               span[i] = i+1; //mtlb agar stack empty ho gaya to iska mtlb ye hai ki current price sabse bada hai to iska span i+1 hoga

        }else {
            int prevHigh = s.peek();//mtlb agar stack empty nahi hai to iska mtlb ye hai ki current price se bada price top element pe hai to iska span i-prevHigh hoga
            span[i] = i-prevHigh;
        }
        s.push(i);//push the index of the current element in the stack

    }
}

    
    
    public static void main(String args[]){
        int stocks[] = {100,80,60,70,60,85,100};
        int span[] = new int[stocks.length];        
        stockSpan(stocks,span);

        for(int i=0;i<span.length;i++){
            System.out.println(span[i]+" ");

     }
    }
}

