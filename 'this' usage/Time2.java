class Time
{
    private int h, m, s;

    Time(int h, int m, int s)
    {
        this.h = h;
        this.m = m;
        this.s = s;
    }

    void add(Time t1, Time t2)
    {
        this.h = t1.h + t2.h;
        this.m = t1.m + t2.m;
        this.s = t1.s + t2.s;

        if(this.s >= 60)
        {
            this.s -= 60;
            this.m++;
        }
        if(this.m >= 60)
        {
            this.m -= 60;
            this.h++;
        }
        if(this.h >= 12)
        {
            this.h %= 12;
        }
    }

    void show()
    {
        System.out.println(h + ":" + m + ":" + s);
    }
}

class Time2
{
    public static void main(String[] args)
    {
        Time t1 = new Time(3,45,23);
        Time t2 = new Time(4,15,45);
        Time t3 = new Time(0,0,0);

        t3.add(t1, t2);

        t1.show();
        t2.show();
        t3.show();
    }
}