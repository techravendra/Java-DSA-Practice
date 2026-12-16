package recursion;

public class RecursionBasicspart2 {
    public static void printBinString(int n,int lastplace,String str){
        //base case
        if(n==0){
            System.out.println(str);
            return;
        }
        //kam
       // if(lastplace == 0){
           // str.append("0");
           //sit 0 on chair n
        //    printBinString(n-1, 0, str.append("0"));
        //    printBinString(n-1, 1, str.append("1"));

        // }
        // else{
        //     printBinString(n-1, 0, str.append("0"));
        // }
        //kam
        printBinString(n-1, 0, str + "0");
        if(lastplace == 0){
            printBinString(n-1, 1, str + "1");
        }
        

    // public static int friendPair(int n){
    //     //base case
    //     if(n==1||n==2){
    //         return n;
    //     }
        //choice
        //single
        // int fnm1 = friendPair(n-1);
        // //pair
        // int fnm2 = friendPair(n-2);
        // int pairWays = (n-1)*fnm2;
        // //total ways
        // int totWays = fnm1 + pairWays;
        // return totWays;
        //  return friendPair(n-1) + (n-1)*friendPair(n-2);

    }
    // public static void removeDuplicates(String str,int idx,StringBuilder newStr,boolean map[] ){
    //     if(idx == str.length()){
    //         System.out.println(newStr);
    //         return ;
    //     }
    //     //kam
    //     char currChar = str.charAt(idx);
    //     if (map[currChar-'a']==true){
    //         //dupllicate
    //         removeDuplicates(str, idx+1, newStr, map);
    //     }
    //     else{
    //         map[currChar -'a']=true;
    //         removeDuplicates(str, idx+1, newStr.append(currChar), map);
    //     }
    // }
    // // public static int tillingProblem(int n){
    // //     //base case 
    //     if(n==0||n==1){
    //         return 1;
    //     }

    //     //kam recursive function
    //     //vertical choice
    //     int fnm1 = tillingProblem(n-1);

    //     //horizontal
    //     int fnm2 = tillingProblem(n-2);

    //     //total ways
    //     int totWays = fnm1+fnm2;
    //     return totWays;
    // }


    public static void main(String args[]){
        //System.out.println("Binary String");
       // printBinString(3, 0, "");
       //System.out.println(friendPair(3));
        // String str = "appnnacollege";
        // removeDuplicates(str, 0, new StringBuilder(""), new boolean[26]);
    // System.out.println(tillingProblem(6));
}
}






