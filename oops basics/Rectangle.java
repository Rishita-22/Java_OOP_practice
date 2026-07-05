class Rectangle
{
    private double length, breadth;

    Rectangle(double l, double b)
    {
        length = l;
        breadth = b;
    }

    void disp()
    {
        System.out.println("Length = " + length);
        System.out.println("Breadth = " + breadth);
        System.out.println("Area of Rectangle = " + (length * breadth));
        System.out.println("Perimeter of Rectangle = " + (2 * (length + breadth)));
    }
}

class RectangleDemo
{
    public static void main(String args[])
    {
        Rectangle r = new Rectangle(10, 5);
        r.disp();
    }
}
s