package tp1;
public class Point{
    double x,y;
    static int nInstances;
    public Point(double x , double y){
        this.x=x;
        this.y=y;
        nInstances++;
    }
    public Point(){
        this(0,0);
    }
    public double getx(){
        return this.x;
    }

    public double gety(){
        return this.y;
    }

    public void setx(double x){
        this.x=x;
    }

    public void sety(double y){
        this.y=y;
    }
    @Override
    public String toString(){
        return ("("+this.x+","+this.y+")");
    }
    public static int getnInstances(){
        return nInstances;
    }

    public void translation(double dx, double dy){
        this.x=this.x + dx;
        this.y=this.y + dy;
    }

    public void homothetie(Point centre, double k){
        //this.x=this.x-centre.getx()+k;
        //this.y=this.y-centre.gety()+k;
        this.homothetie(centre.getx(),centre.gety(),k);
    }
    public void homothetie(double centreX, double centreY, double k){
        this.x=centreX+k*(this.x-centreX);
        this.y=centreY+k*(this.y-centreY);
    }
}