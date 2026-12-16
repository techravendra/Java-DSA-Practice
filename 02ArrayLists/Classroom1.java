
package ArrayLists;
import java.util.*;

/**
 * Classroom1
 */
public class Classroom1 {
    //public static int storeWater(ArrayList<Integer>height){
       // int maxWater = 0;
        //brute force O(n^2)
        // for(int i = 0;i<height.size();i++){
        //     for(int j = i+1;j<height.size();j++){
        //         int ht = Math.min( height.get(i),height.get(j));
        //         int width = j-1;
        //         int currWater = ht*width;
        //         maxWater = Math.max(maxWater,currWater);

        //     }

        // }
        // return maxWater;

   // }
   //2 pointer
//    public static int storeWater(ArrayList<Integer>height){
//     int maxWater = 0;
//     int lp = 0;
//     int rp = height.size()-1;
//     while(lp<rp){
//         //calculate water area
//         int ht = Math.min(height.get(lp),height.get(rp));
//         int width = rp-lp;
//         int currWater = ht*width;
//         maxWater= Math.max(maxWater,currWater);
//         //update ptr
//         if(height.get(lp) < height .get(rp)){
//             lp++;
//         }
//         else{
//             rp--;
//         }
//     }
//     return  maxWater;
// }
    //brute force
   // public static boolean pairSum1(ArrayList<Integer>list,int target){
    //     for(int i = 0;i<list.size();i++){
    //         for(int j = i+1;j<list.size();j++){
    //             if(list.get(i)+list.get(j)==target){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // }
    // 2 parameter  
//         int lp = 0;
//         int rp = list.size()-1;
//         while(lp!=rp){
//             //case1
//             if(list.get(lp)+list.get(rp )==target){
//                 return true;
//             }
//             //case 2
//             if(list.get(lp)+list.get(rp )<target){
//                 lp++;
//         } else{
//             //case3
//             rp--;
//         }
//      }
//         return false;

// }
public static boolean pairSum2(ArrayList<Integer>list,int target){
    int pivot =-1;
    int n = list.size();

    for(int i = 0;i<list.size();i++){
        if(list.get(i)>list.get(i+1)){//breaking point 
            pivot = i;
            break;

        }
    }
    int lp = pivot+1;//smallest
    int rp = pivot;//largest

    while(lp!=rp){
        //case 1
        if(list.get(lp)+list.get(rp)==target){
            return true;
        }
        if(list.get(lp)+list.get(rp)<target){
            lp = (lp+1)%n;
         }else{
            //case3
            rp = (n+rp-1)%n;
         }
    
    }
    return false;


}
        

     public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        //1,8,6,2,5,4,8,3,7
        // height.add(1);
        // height.add(8);
        // height.add(6);
        // height.add(2);
        // height.add(5);
        // height.add(4);
        // height.add(8);
        // height.add(3);
        // height.add(7);
    //1,2,3 ,4 5,6 sorted and roated
    list.add(11);
    list.add(15);
    list.add(6);
    list.add(8);
    list.add(9);
    list.add(10);

    int target = 10;
    System.out.println(pairSum2(list, target));
    


       // System.out.println(storeWater(height));

//         ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
//             ArrayList<Integer> list1 = new ArrayList<>();     
//             ArrayList<Integer> list2 = new ArrayList<>(); 
//             ArrayList<Integer> list3 = new ArrayList<>(); 

//             for(int i = 1;i<=5;i++){
//                list1.add(i*1);//(1,2,3,4,5)
//                list2.add(i*2);//(2,4,6,8,10)
//                list3.add(i*3);//(3,5,9,12,15)
//             }


//         mainList.add(list1);
//         mainList.add(list2);
//         mainList.add(list3);
        

//         System.out.println(mainList);
//          for(int i = 0;i<mainList.size();i++){
//              ArrayList<Integer>CurrList= mainList.get(i); 
//              for(int j= 0;j<CurrList.size();j++){
//                  System.out.print(CurrList.get(j)+" ");
//              } 
//              System.out.println(); 
//             }
//     }
// 
    }
}


    