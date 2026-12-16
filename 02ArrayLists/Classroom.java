package ArrayLists;
import java.util.ArrayList;
import java.util.*;

public class Classroom {
    public static void main(String args[]){
        //ClassName = objectName = new ClassName ();
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();
         list.add(1);//O(1)
         list.add(2);
         list.add(3);
        list.add(4);
      //  list.add(1,9);//O(n)
        System.out.println( list.size());

        //System.out.println(list);
        //print arraylist
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i) + " " );
        }
            System.out.println();
        // //get opr
        // int element = list.get(2);
        // System.out.println(element);
        // //remove opr
        // list.remove(2);
        // System.out.println(list);
        //set opr
      //  list.set(2,10);
    //    System.err.println(list);
        //contains opr
//System.out.println( list.contains(1));
  //     System.out.println( list.contains(11));





    } 
}
    
