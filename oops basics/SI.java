class SimpleInterest
{
    private double p, r, t;

    SimpleInterest(double p, double r, double t)
    {
        this.p = p;
        this.r = r;
        this.t = t;
    }

    void disp()
    {
        double si = (p * r * t) / 100;
        System.out.println("Principal = " + p);
        System.out.println("Rate = " + r);
        System.out.println("Time = " + t);
        System.out.println("Simple Interest = " + si);
    }
}

class SIDemo
{
    public static void main(String args[])
    {
        SimpleInterest s = new SimpleInterest(1000, 5, 2);
        s.disp();
    }
}
