package W11;


public class ShapeApp 
{
    public static void main(String[] args) 
    {
        Shape[] shapes=new Shape[2];
        shapes[0]=new Rectangle(10,5);
        shapes[1]=new Circle(7);

        for (Shape s:shapes) 
        {
            s.displayShapeInfo();
            if (s instanceof Drawable) 
            {
                ((Drawable)s).draw();
            }
        }
    }
}
