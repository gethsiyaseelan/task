import java.util.Scanner;
public class Food{
   String name;
   int days;
   String plantype;
   int amt;
   public Food (String name){
      this.name=name;
      this.days=7;
      this.amt=100;
   }
   public Food(String name,int days){
      this.name=name;
      this.days=days;
      this.amt=90;
   }
   public Food(String name,int days,String plantype){
      this.name=name;
      this.days=days;
      this.plantype=plantype;
   }
   void calculatePlantype(){
      if(amt==80){
         System.out.println("Basic");
      }
      else if(amt==120){
         System.out.println("premium");
      }
      else{
         System.out.println("invalid");
      }
      }
      void calculateAmt(){
         int total=days*amt;
         if(days>15){
            discount=total*(10/100);
         }
         finalAmount =total-discount;
      }
      void displayFood(){
         System.out.println("Name : "+name);
          System.out.println("days : "+days);
           System.out.println("Plan type : "+plantype);
            System.out.println("amt : "+amt);
             System.out.println("Total : "+finalAmount);
      }
      public static void main(String[]args){
         Food f1=new Food("Rice",12,"premium",350);
           Food f2=new Food("Idli",50,"basic",850);
             Food f3=new Food("Sambar saatham",17,"premium",700);
               Food f4=new Food("Rasam",65,"basic",600);
               f1.displayFood();
                f2.displayFood();
                 f3.displayFood();
                  f4.displayFood();
      }
   }
