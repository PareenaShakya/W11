package W11;


public class Wheat extends Crop implements Transportable 
{
    public Wheat(double landArea) 
    {
        super("Wheat", "Winter", landArea);
    }
    @Override
    public double calculateYield() 
    {
        return landArea*3.2;
    }
    @Override
    public double calculateWaterRequirement() 
    {
        return landArea*8000;
    }
    @Override
    public double calculateTransportCost() 
    {
        return landArea*2000;
    }
    @Override
    public String getTransportMethod() 
    {
        return "Mini Truck";
    }
}
