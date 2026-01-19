package W11;




public class Maize extends Crop implements Transportable 
{

    public Maize(double landArea) 
    {
        super("Maize", "Hill Season", landArea);
    }
    @Override
    public double calculateYield() 
    {
        return landArea*2.5;
    }

    @Override
    public double calculateWaterRequirement() 
    {
        return landArea*5000;
    }

    @Override
    public double calculateTransportCost() 
    {
        return landArea*1500;
    }

    @Override
    public String getTransportMethod() 
    {
        return "Porter/Mule Transport";
    }
}
