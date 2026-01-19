package W11;



public abstract class Delivery
{
    private int orderId;
    private double distanceInKm;
    private String pickUpLocation;
    private String dropOffLocation;
    
    public Delivery(int orderId,double distanceInKm,String pickUpLocation,String dropOffLocation)
    {
        this.orderId=orderId;
        this.distanceInKm=distanceInKm;
        this.pickUpLocation=pickUpLocation;
        this.dropOffLocation=dropOffLocation;
    }
    
    //concrete methods --> method body
    public int getOrderId()
    {
        return this.orderId;
    }
    
    public double getDistance()
    {
        return this.distanceInKm;
    }
    
    public String pickUpLocation()
    {
        return this.pickUpLocation;
    }
    
    public String getdropOffLocation()
    {
        return this.dropOffLocation;
    }
    
    //abstract methods --> does not have method body
    abstract double calculateCharge();
    abstract double estimateTime();
}