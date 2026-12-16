package recursion;

public class RecursionBasics {
    public static int optimizedpower(int x,int n){//0(logn)
        //base case
        if(n==0){
            return 1;
        }
        //n is even
       int halfPower=optimizedpower(x,n/2);
       int halfPowerSq = halfPower*halfPower;
       //n is odd
       if(n%2!=0){
        halfPowerSq = x*halfPowerSq;
       }
       return halfPowerSq;
    }

    // public static int power(int x,int n){
    //     //base case
    //     if(n==0){
    //         return 1;
    //     }
        
    // //   int Xnm1  = power (x,n-1);
    // //   int Xn = x*Xnm1;
    // //     return Xn;
    // return x*power(x,n-1);
    // }
    // public static int lastOccur(int arr[],int i,int key){
    //     //base case
    //     if(i==arr.length){
    //         return -1;
    //     }
    //     int isFound = lastOccur(arr,i+1,key);
    //     if(isFound == -1 && arr[i]==key){
    //         return i;

    //     }
    //     //returning the index of last occurrence
    //     return isFound;
    //     }
        

    
    

    // public static int firstOccur(int arr[],int key,int i){
    //     //base case
    //     if(i==arr.length){
    //         return-1;
    //     }
    //     if(arr[i]==key){
    //         return i ;
    //     }
    //     return firstOccur(arr,key,i+1);
    // }
    // public static boolean isSorted(int arr[],int i){
    //     //base case
    //     if(i==arr.length-1){
    //         return true;
    //     }
    //     //recursive case
    //     if(arr[i]>arr[i+1]){
    //         return false;
    //     }
        
    //         return isSorted(arr,i+1);
    // }
    // public static int fibNacci(int n){
    //     //base case
    //     if(n==0 || n==1){
    //         return n;
    //     }
    //     int fnm1 = fibNacci(n-1);
    //     int fnm2 = fibNacci(n-2);
    //     int fn = fnm1 + fnm2;
    //     return fn;
    // } 

    // public static int calSum(int n){
    //     //base case
    //     if (n==1)
    //     {
    //         return 1;
    //     }
    //     int Snm1 = calSum(n-1);
    //     int sn  = n +Snm1;
    //     return sn;  
    // }
    // public static int  fact(int n){
    //     //base case
    //     if (n==0){
    //         return 1;
    //     }
    //     int fnm1 = fact(n-1);
    //     int fn = n*fnm1;
    //     return fn;
    // }


//     public static void printInc(int n){
//         //base 
//         if (n==1){
//             System.out.print(n+" ");
//             return;
//         }
//         //recursive
//         printInc(n-1);
//         System.out.print(n+" ");
//     }
//     //public static void printDec(int n){
//         // Base case
// //         if(n == 1){
//             System.out.println(n);
//             return;
//         }
//         System.out.println(n +" ");
//         printDec(n-1);
//     }
     public static void main(String args[]) {
        System.out.println(optimizedpower(2,5));
       //  int arr[] = {1,2,3,5,4,6,5};
         //System.out.println(lastOccur(arr,0,5));
         //System.out.println(firstOccur(arr,5,0));
         //System.out.println(isSorted(arr,0));
         //System.out.println(fibNacci(n));
         //fact(5);
         //System.out.println(calSum(20));
     }
    }
 



