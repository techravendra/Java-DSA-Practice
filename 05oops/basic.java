package oops;

public class basic {
   
    public static void main(String[] args) {
        Pen p1 = new Pen ();//created a pen object called p1
        p1.setColor("blue");
        System.out.println (p1.color ); 
        p1.setTip(5);
        System.out.println(p1.tip);
        p1.setColor("yellow");
        System.out.println (p1.getColor());
        //BankAccount myAcc = new BankAccount();
       // myAcc.username = "ravendratiwari";
        //myAcc.setPassword("abcdjewklw");


    }
    
}
class BankAccount{
  //  public String username;
    //private String password ;
    //public void setPassword(String pwd){
      //  password = pwd;
    //}
}
class Pen{
    //property
    String color ;
    int tip ;

    String  getColor (){
        return this.color;
    }
    int getTip(){
return this.tip;
    } 

    void setColor (String newColor){
        this.color = newColor;
    }
    void setTip(int newTip){
       this.tip = newTip; 
    } 
}
class Student{
    //property
    String name ;
    float age ;
    float percentage;

    void calpercentage (int phy,int chem,int math){
        percentage= (phy+chem+math)/3;
    }
} 
