public class Punkt {
    double x;
    double y;
    Punkt()
    {

        this.x=0.0;
        this.y=0.0;
    }

    Punkt(double dlugosc,double szerokosc)
    {
        this.x=dlugosc;
        this.y=szerokosc;
    }

    public void przesun(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }


}
