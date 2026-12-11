class Prostokat
{
    double dlugosc;
    double szerokosc;
    Punkt srodek;

    Prostokat()
    {
        this.dlugosc=0.0;
        this.szerokosc=0.0;
    }

    Prostokat(double dlugosc,double szerokosc)
    {
        this.dlugosc=dlugosc;
        this.szerokosc=szerokosc;
        this.srodek = new Punkt();
    }

    public Prostokat(double dlugosc, double szerokosc, Punkt srodek) {
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
        this.srodek = srodek;
    }


    public void przesun(double u, double v) {
        this.srodek.x += u;
        this.srodek.y += v;
    }

    double pole()
    {
        return dlugosc*szerokosc;
    }

    double obwod(){
       return (2 * dlugosc) + (2 * szerokosc);
    }


}