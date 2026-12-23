import java.util.Scanner;
public class Airport{
   String Name;
   int weight;
   String travelclass;
   int fee=0;
   public Airport(String Name){
      this.Name=Name;
      this.weight=15;
      this.travelclass="Economy";
   }
   public Airport (String Name,int weight){
      this.Name=Name;
      this.weight=weight;
      this.travelclass="Economy";
   }
   public Airport(String Name,int weight,String travelclass){
      this.Name=Name;
      this.weight=weight;
      this.travelclass=travelclass;
   }
      void CalculateFee(){
         int fee=0;
         if(weight<=15){
           System.out.println(fee);
         }
         else{
            fee=(weight-15)*200;
         }
      }
         void CalculateBusiness(){
            if(weight<=25){
              System.out.println(fee);
            }
            else{
               fee=(weight-25)*100;
            }
         }
            void displayPassenger(){
               if(travelclass.equals("Buisness")){
                  CalculateBusiness();
               }
               else{
                  CalculateFee();
               }
               System.out.println("Passenger name : " + Name);
               System.out.println("Weight of baggage : " + weight);
               System.out.println("Travel class : " + travelclass);
            }
            public static void main(String[]args){
               Airport p1=new Airport("gethsi",50,"business");
               Airport p2=new Airport("rishii",27,"business");
               Airport p3=new Airport("babzz",13,"Economy");
               p1.displayPassenger();
               p2.displayPassenger();
               p3.displayPassenger();

            }
         }
      
