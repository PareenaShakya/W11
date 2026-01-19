package W11;


public class FarmApp 
{
    public static void main(String[] args) 
    {
        Crop[] crops = new Crop[3];
        crops[0] = new Rice(1.5);
        crops[1] = new Wheat(2.0);
        crops[2] = new Maize(1.0);

        for (Crop c : crops) 
        {
            c.displayCropInfo();
            if (c instanceof Transportable) 
            {
                Transportable t = (Transportable) c;
                System.out.println("Transport Method: " + t.getTransportMethod());
                System.out.println("Transport Cost: Rs " + t.calculateTransportCost());
            }
        }
    }
}
