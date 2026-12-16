package greedyalgorithm;
import java .util.*;

public class IndianCoins {
    public static void main(String args[]){
        Integer Coins []= {1,2,5,10,20,50,100,500,2000};

       Arrays.sort(Coins,Comparator.reverseOrder());

       int CountOfCoins = 0;
       int amount =10035;
       ArrayList<Integer> ans = new ArrayList<>();

       for(int i = 0;i<Coins.length;i++ ){
            if(Coins [i]<=amount){
                while(Coins[i]<=amount){
                CountOfCoins ++;
                  ans.add(Coins[i]);
                  amount -= Coins[i];

                }
            }
       }
       System.out.println("total min coins use ="+CountOfCoins);
        for(int i = 0;i<ans.size();i++){
            System.out.println(ans.get(i)+" ");
       }

    }
    
}
