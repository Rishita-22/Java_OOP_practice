class Time
{
    int h, m, s;   

    Time(int h, int m, int s)
    {
        this.h = h;
        this.m = m;
        this.s = s;
    }

    void show()
    {
        System.out.println(h + ":" + m + ":" + s);
    }
}

class Time1
{
    public static void main(String[] args)
    {
        Time t1 = new Time(3,45,23);
        Time t2 = new Time(4,15,45);
        Time t3 = new Time(0,0,0);

        t3.h = t1.h + t2.h;
        t3.m = t1.m + t2.m;
        t3.s = t1.s + t2.s;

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

        t1.show();
        t2.show();
        t3.show();
    }
}