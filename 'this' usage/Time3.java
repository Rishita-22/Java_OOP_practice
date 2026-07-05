class Time
{
    private int h, m, s;

    Time(int h, int m, int s)
    {
        this.h = h;
        this.m = m;
        this.s = s;
    }

    Time add(Time t2)
    {
        Time t3 = new Time(0,0,0);

        t3.h = this.h + t2.h;
        t3.m = this.m + t2.m;
        t3.s = this.s + t2.s;

        if(t3.s >= 60)
        {
            t3.s -= 60;
            t3.m++;
        }
        if(t3.m >= 60)
        {
            t3.m -= 60;
            t3.h++;
        }
        if(t3.h >= 12)
        {
            t3.h %= 12;
        }

        return t3;
    }

    void show()
    {
        System.out.println(h + ":" + m + ":" + s);
    }
}

class Time3
{
    public static void main(String[] args)
    {
        Time t1 = new Time(3,45,23);
        Time t2 = new Time(4,15,45);

        Time t3 = t1.add(t2);

        t1.show();
        t2.show();
        t3.show();
    }
}