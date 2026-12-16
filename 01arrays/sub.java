package arrays;

public class sub {
    public static void maxSubarrays(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer .MIN_VALUE;
        int prefix []= new int[numbers.length];
        //calculate prefix array
        for (int i =1;i<prefix.length;i++ ){
            prefix[i]= prefix [i-1]+numbers[i];
        }
        for(int i = 0;i<numbers.length;i++){
            int start= i;
            for(int j = i;j<numbers.length;j++){
                int end = j;
                currSum= 0;
                currSum= start==0?prefix[end]:prefix [end]-prefix[start-1];
                
               // for(int k = start; k<=end;k++){//print
                 //   //subarray sum
                   // currSum+= numbers[k];
                  // }   
                        if(maxSum<currSum){
                            maxSum = currSum;
                        }
                }
            }
                System.out.println("max sum = "+maxSum);

            }
            
    public static void main(String[] args) {
        int numbers[] = { 2, 4,6,8,10 };
        maxSubarrays(numbers);
    }
    
}
