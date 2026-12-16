package arrays;

public class kudans {
    public static void kadanes(int numbers[]){
        int MS= Integer.MIN_VALUE;
        int CS = 0;
        for(int i = 0;i<numbers.length;i++){
            CS = CS+numbers[i];
            if(CS<0){
                CS=0;
            }
            MS = Math.max(CS,MS);
        }
        System.out.println("our max subarray sum is :"+MS);
    }
    
public static void main(String args[]){
    int numbers[]={2,-3,4,-1,-2,1,5,-3};
    kadanes(numbers);
    }
}

