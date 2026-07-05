class Rectangle {
    int length, breadth;

    Rectangle() {
        length = 0;
        breadth = 0;
    }

    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }

    void area() {
        System.out.println("Area = " + (length * breadth));
    }

    void perimeter(){
        System.out.println("Perimeter = " + 2*(length+breadth));
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5,3);
        Rectangle r3 = new Rectangle(4, 6);

        r1.area();   // 0
        r2.area();   // 15
        r3.area();   // 24

        r1.perimeter();   // 0
        r2.perimeter();   // 16
        r3.perimeter();   // 20
    }
}
