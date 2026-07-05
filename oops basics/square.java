class Square
{
    private double side;

    Square(double s)
    {
        side = s;
    }

    void disp()
    {
        System.out.println("Side of Square = " + side);
        System.out.println("Area of Square = " + (side * side));
        System.out.println("Perimeter of Square = " + (4 * side));
    }
}

class SquareDemo
{
    public static void main(String args[])
    {
        Square sq = new Square(5);
        sq.disp();
    }
}
