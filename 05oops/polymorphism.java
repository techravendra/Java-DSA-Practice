package oops;
//function overloading concept here
public class polymorphism {
    public static void main(String args[]){
//         calculator calc = new calculator();

//         System .out.println(calculator.multiply((float)4.5,(float)5.4));
//         System .out.println(calculator.multiply(5,5));
//         System .out.println(calculator.multiply(875,567));
            Deer d = new Deer();
            d.eat();
        


//   
  }
}

    

// }
// class calculator{
// static int  multiply(int a,int b){
//     return a*b;

// } 
// static double multiply(double a,double b){
//     return a*b;
// }
//    static float multiply(float a,float b){
//     return a*b;
//   }

class Animal{
    void eat(){
        System.out.println("eats something");
    }
}
    class Deer extends Animal{
        void eat(){
            System.out.println("eats grass ");
        }
    }
    

