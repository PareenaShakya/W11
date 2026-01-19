package W11;



public class BikeDelivery extends Delivery
{
    private static final double PER_KM_CHARGE=50;
    private static final double MIN_PER_KM=3;
    public BikeDelivery(int orderId,double distanceInKm,String pickUpLocation,String dropOffLocation)
    {
        super(orderId,distanceInKm,pickUpLocation,dropOffLocation);
    }
    @Override
    public double calculateCharge()
    {
        return super.getDistance()*PER_KM_CHARGE;
    }
    @Override
    public double estimateTime()
    {
        return super.getDistance()*MIN_PER_KM;
    }
}