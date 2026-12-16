package oops;

public class inheritance {
    public static void main(String[] args) {
       // Dog dobby = new Dog();
       // dobby.eat();
        //dobby.legs = 4;
        //System.out.println(dobby.legs);
        mammal goat = new mammal();
        goat.walk();
        System .out.println("goat is walk");
        
    }
    
}
//base class
class Animal {
    String color;
    void eat(){
        System.out.println("eats");

    }
    void breathe(){
        System.out.println("breathes");
    }
}
class mammal extends Animal{
   // int legs;
   void walk(){
        System.out.println("walks");
   }
}
//class Dog extends mammal{
  // String breed;
//}

class Fish extends Animal{
    void swim (){
        System.out.println("swim");
    }
}
class bird extends Animal{
    void fly (){
        System.out.println("fly");
    }
}
