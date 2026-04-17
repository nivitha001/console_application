public class Pizza {
    private int price;
    private boolean veg;
    private int extraCheesePrice=100;
    private int extraToppingsPrice=150;
    private int packBack=20;
    private int basePizza;
    private boolean isExtraCheeseAdded=false;
    private boolean isExtraToppingsAdded=false;
    private boolean isOptedForTakeAway=false;


    public Pizza(boolean veg) {
        this.veg = veg;

       if(this.veg){
           this.price=300;
       }
       else{
           this.price=400;
       }
        basePizza = this.price;
    }
   public void addExtraCheese(){
       isExtraCheeseAdded=true;
       // System.out.println("extra cheese added");
        this.price += extraCheesePrice;
   }
   public void addExtraToppings(){
        isExtraToppingsAdded=true;
       // System.out.println("extra toppings added");
       this.price +=extraToppingsPrice;
   }
   public void takeAway(){
        isOptedForTakeAway=true;
      //  System.out.println("packback is take away");
        this.price +=packBack;
   }
   public void getBill(){
        String bill="";
        System.out.println( "pizza:"+basePizza);
        if(isExtraCheeseAdded){
            bill+="extra cheese added : "+extraCheesePrice +"\n";
        }
        if(isExtraToppingsAdded){
            bill+="extra toppings added : "+extraToppingsPrice +"\n";
        }
        if(isOptedForTakeAway){
            bill+="extra takeaway addded : "+packBack+"\n";
        }
        bill+="bill "+this.price+ "\n";
        System.out.println(bill);
   }
}
