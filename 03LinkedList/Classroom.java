
import java.util.LinkedList;

public class Classroom  {
    public static void main(String args[]){
        //creating - objects int ,flot,boolean,character,string
        LinkedList<Integer>ll = new LinkedList<>();
        //add elements
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);
        //0,1,2
        System.out.println(ll);
        //remove elements
        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll);



    }
    
}
