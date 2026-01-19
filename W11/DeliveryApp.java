package W11;



public class DeliveryApp
{
    public static void main(String[] args)
    {
        Delivery d1=new BikeDelivery(101,12,"Budhanilkantha","Jawlakhel");
        System.out.println(d1.calculateCharge());
    }
}