package arrays.strings;
import java .util.*;

public class strings {
    public static void printletters(String str){
        for(int i = 0;i<str.length();i++){
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }
        //char arr[]= {'a','b','c','d'};
    public static void main(String args[]){
        //char arr[]= {'a','b','c','d'};
   //     String str = new String("xyz");
     //   //string are immutable in java
       // Scanner sc = new Scanner(System.in);
        //String name;
         //name=  sc.nextLine();
         //System.out.println(name);
         //String fullname = "ravendra tiwari"; 
         //System.out.println(fullname.length());
         //concatenation of string
        String firstName = "ravendra";
        String lastName = "tiwari";
        String fullName = firstName + " " + lastName;
        printletters(fullName);
        
    }
    
}
