package tp1;
public class Cercle extends Point{
    private Point centre;
    double r ;
    public Cercle (Point centre, double r){
        this.centre=centre;
        this.r= r ;
    }

    public double getRayon(){
        return this.r;
    }

    public void setRayon(double r){
        this.r=r;
    }
    
    @Override
    public String toString(){
    return ("le cercle du centre "+super.toString()+" et de rayon "+this.r+")");
    }

    @Override
    public void translation(double dx, double dy){
        super.x=super.x + dx;//on utilise super.x
        this.y=this.y + dy;
    }
    @Override
    public void homothetie(Point centre, double k){
        //this.x=this.x-centre.getx()+k;
        //this.y=this.y-centre.gety()+k;
        this.homothetie(centre.getx(),centre.gety(),k);
        this.r=this.r*k;
    }
    @Override
    public void homothetie(double centreX, double centreY, double k){
        super.x=centreX+k*(super.x-centreX);
        super.y=centreY+k*(super.y-centreY);
        this.r=this.r*k;
    }
    //ça marche avec this car on est entrain de manipuler l'objet (Point) 
    //créer depuis la déclaration de l'objet cercle car cette class hérite tout ce qu'il ya 
    //dans la classe mère (classe Point)

}