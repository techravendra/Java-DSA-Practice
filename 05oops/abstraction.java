package oops;

public class abstraction {
    public static void main (String args[]){
    //     Horse h = new Horse();
    //     h.eat();
    //     h.walk();
    //    // System.out.println(h.color);

   // chicken ch = new chicken();
    //ch.eat();
    //ch.walk();
    Mustang myhorse = new Mustang();
    //Animal -> horse->Mustang 

    }  
}
  abstract 
  class Animal{
    String color ;
    Animal (){
        System.out.println("animal constructor called");
    }
     void eat(){
         System.out.println("Animal eats");
     }


      abstract void walk();
     
    }

    class Horse extends Animal{
        Horse(){
            System.out.println("horse constructor called");
        }
        void changecolor(){
            color = "dark brown";
        }
     void walk(){
    System.out.println("walks on 4 legs");
            }
        } 
        class Mustang extends Horse{
            Mustang(){
                System.out.println("  Mustang constructor called");

            }
        }

         class chicken extends Animal{
            void chnagecolor(){
                color = "yellow ";
            }
            void walk(){
                System.out.println("walks on 2 legs");
            }
         }


